package com.alan.servlet.listener;

import java.util.Date;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.alan.cms.constant.Constant;
import com.alan.socket.ManageSocketHandler;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;

import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;

@WebListener
@Configuration
@PropertySource({"classpath:config/${spring.profiles.active}.redis.properties"})
public class PushDaemonWebAppListener implements ServletContextListener, Runnable{

    private Thread thread;
    private boolean isShutdown = false;
    JedisPoolConfig jedisPoolConfig;
    JedisPool pool;
    Jedis jedis;

    @Autowired
	private Environment env;

    /**
     * @author 김태경
     * @desc setDaemon 의존 쓰레드로 설정 하여 서버 종료시 자동으로 종료되게 설정
     */
    public void startDaemon() {
        if (thread == null) {
            thread = new Thread(this, "Daemon thread for background task");
            thread.setDaemon(true);
        }
        if (!thread.isAlive()) {
            thread.start();
        }
    }

    /**
     * @author 김태경
     * @desc 자신의 서버키를 구독 하며 셋탑 레디스 캐쉬를 업데이트 하고 소켓을 통해 관리자에게 메세지를 전달한다.
     */
	public void run() {
    		Thread currentThread = Thread.currentThread();
            System.out.println("######### Contruct DaemonNotify : " + Thread.currentThread().getName() + " ########");
            String hostName 				= env.getProperty("alan.redis.hostName");
            String port 					= env.getProperty("alan.redis.port");
            String password 				= env.getProperty("alan.redis.password");
            String timeout 					= env.getProperty("alan.redis.timeout");
            String myServerkey = "";
			try {
				myServerkey = env.getProperty("alan.redis.serverdaemonkey") + Constant.serverUuid;
			} catch (Exception e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}

            System.out.println("######### redis server config ########");
            System.out.println("######### host : " + hostName + " ########");
            System.out.println("######### port : " + port + " ########");
            System.out.println("######### password : " + password + " ########");
            System.out.println("######### timeout : " + timeout + " ########");
            System.out.println("######### myServerkey : " + myServerkey + " ########");

            jedisPoolConfig = new JedisPoolConfig();
            pool = new JedisPool(jedisPoolConfig, hostName, Integer.parseInt(port), Integer.parseInt(timeout), password);
            jedis = pool.getResource();
            jedis.select(1);
    		int i = 0;

    		while (currentThread == thread && !this.isShutdown) {
    			try {
	    			String resStr = null;
	    			if (i > 0) {
	    				List<String> res_article_mst = jedis.brpop(10, myServerkey);
	    				if (res_article_mst != null && res_article_mst.size() > 0) {
	    					resStr = res_article_mst.get(1);
	    				}
	    			} else {
	    				resStr = jedis.rpop(myServerkey);
	    			}
	    			if (resStr != null && !resStr.equals("")) {
	    				System.out.println("[ DaemonNotify : " + Thread.currentThread().getName() + "]");
						Gson gson = new Gson();
						JsonObject message = gson.fromJson(resStr, new TypeToken<JsonObject>(){}.getType());
						System.out.println("==============NATIVE MESSAGE=============");
						System.out.println("message : "+message);
						System.out.println("=========================================");
						JsonObject header = message.get("header").getAsJsonObject();
						String topic = header.get(Constant.TOPIC).getAsString();
						switch (topic) {
						case Constant.TOPIC_A_LOGIN:
							this.sendLogin(message);
							break;
						case Constant.TOPIC_A_LOGOUT:
							this.sendLogout(message);
							break;
						case Constant.TOPIC_NOTICE:
							this.sendNotice(message);
							break;
						case Constant.TOPIC_E_NOTICE:
							this.sendEmergencyNotice(message);
							break;
						case Constant.TOPIC_RESET:
							this.sendReset(message);
							break;
						case Constant.TOPIC_THEME:
							this.sendTheme(message);
							break;
						case Constant.TOPIC_IOT:
							this.sendIot(message);
							break;
						case Constant.TOPIC_MANAGE:
							this.sendManage(message);
							break;
						case Constant.TOPIC_FRONT:
							this.sendFront(message);
							break;
						case Constant.TOPIC_SHOPPING:
							this.sendManageMall(message);
							break;
						default:
							break;
						}

	    				i = 0;
	    			} else {
	    				System.out.println("[ daemon DaemonNotify " + Thread.currentThread().getName() + " is alive now : "+ new Date() + "]");
	    				i++;
	    			}
    			}catch (Exception e) {
					e.printStackTrace();
				}
    		}
    }

    /**
     * @author 김태경
     * @desc 서버 시작시 컨텍스트 초기화 메서드
     */
    public void contextInitialized (ServletContextEvent event) {
    	//의존객체 주입을 위한 앱컨텍스트의 의존성을 설정 해야한다.
//    	AutowireCapableBeanFactory autowireCapableBeanFactory = WebApplicationContextUtils.getRequiredWebApplicationContext(event.getServletContext()).getAutowireCapableBeanFactory();
//    	autowireCapableBeanFactory.autowireBean(this);
        System.out.println ("== DaemonListener.contextInitialized has been called. ==");
        startDaemon();
    }

    /**
     * @author 김태경
     * @desc 서버 종료시 실행되는 메서드 레디스 자원을 해제한다.
     */
    public void contextDestroyed (ServletContextEvent event) {
        System.out.println ("== DaemonListener.contextDestroyed has been called. ==");
        this.isShutdown = true;
        try{
        	if(pool != null) {
        		if(!pool.isClosed()) pool.close();
        	}

        	if(jedis != null) {
        		if(jedis.isConnected()) jedis.close();
        	}
        	jedisPoolConfig = null;
        	thread.join();
            thread = null;
        }
        catch (InterruptedException ie)
        {
            ie.printStackTrace();
        }
    }

    /**
     * @author 김태경
     * @param message
     * @return
     * @desc 소켓데이터에서 accessToken , lang, sessionId, 정보를 삭제후 json 문자로 바꿔서 리턴한다.
     */
    public static String messageFilter(JsonObject message) {
    	JsonObject header = message.get("header").getAsJsonObject();
    	JsonObject body = message.get("body").getAsJsonObject();
    	JsonObject messageObject = new JsonObject();
    	header.remove("accessToken");
    	header.remove("lang");
    	body.remove("roomList");
    	body.remove("displayList");
    	body.remove("companyId");
    	messageObject.add("header", header);
    	messageObject.add("body", body);

    	System.out.println("========================FILTERED MESSAGE==========================");
    	System.out.println(messageObject.toString());
    	System.out.println("==================================================================");

    	return messageObject.toString();
    }

    /**
     * @topic TO006
     * @author 김태경
     * @param message
     * @desc 통합관리자를 가맹점 채널에 접속 시킨다.
     */
    public void sendLogin(JsonObject message) {
    	JsonObject body = message.get("body").getAsJsonObject();
    	String companyId = body.get("companyId").getAsString();
    	String messageStr = messageFilter(message);
    	//가맹점 채널에 메세지 전송
    	ManageSocketHandler.sendMessageCompanySession(Integer.parseInt(companyId), messageStr);
    }

    /**
     * @topic TO007
     * @author 김태경
     * @param message
     * @desc 통합관리자를 가맹점 채널에서 삭제 시킨다.
     */
    public void sendLogout(JsonObject message) {
    	JsonObject body = message.get("body").getAsJsonObject();
    	String companyId = body.get("companyId").getAsString();
    	String messageStr = messageFilter(message);
    	//가맹점 채널에 메세지 전송
    	ManageSocketHandler.sendMessageCompanySession(Integer.parseInt(companyId), messageStr);
    }
    /**
     * @topic TO001
     * @author 김태경
     * @param message
     * @desc 일반공지사항을 선택된 객실에 연결된 디스플레이 리스트 들과 해당 가맹점 채널에 전송한다.
     */
    public void sendNotice(JsonObject message) {
    	JsonObject body = message.get("body").getAsJsonObject();
    	String companyId = body.get("companyId").getAsString();
    	//룸 아이디 리스트
    	JsonArray roomListArray = body.get("roomList").getAsJsonArray();
    	String messageStr = messageFilter(message);
    	//가맹점 채널에 메세지 전송
    	ManageSocketHandler.sendMessageCompanySession(Integer.parseInt(companyId), messageStr);
    	//선택된 객실 리스트에 메세지 전송
		for(JsonElement o : roomListArray) {
			JsonObject room = o.getAsJsonObject();
			int roomId = room.get("roomId").getAsInt();
			ManageSocketHandler.sendMessageRoomSession(roomId,messageStr);
		}
    }

    /**
     * @topic TO002
     * @author 김태경
     * @param message
     * @desc 긴급공지사항을 선택된 객실에 연결된 디스플레이 리스트 들과 해당 가맹점 채널에 전송한다.
     */
    public void sendEmergencyNotice(JsonObject message) {
    	JsonObject body = message.get("body").getAsJsonObject();
    	String companyId = body.get("companyId").getAsString();
    	//룸 아이디 리스트
    	JsonArray roomListArray = body.get("roomList").getAsJsonArray();
    	String messageStr = messageFilter(message);
    	//가맹점 채널에 메세지 전송
    	ManageSocketHandler.sendMessageCompanySession(Integer.parseInt(companyId), messageStr);
    	//선택된 객실 리스트에 메세지 전송
		for(JsonElement o : roomListArray) {
			JsonObject room = o.getAsJsonObject();
			int roomId = room.get("roomId").getAsInt();
			ManageSocketHandler.sendMessageRoomSession(roomId,messageStr);
		}
    }

    /**
     * @topic TO003
     * @author 정지원
     * @param message
     * @desc 디스플레이 리스트에 리셋 메세지를 전송한다. => 서버부하를 줄이기위해 timer 적용
     */
    public void sendReset(JsonObject message) {
    	JsonObject body = message.get("body").getAsJsonObject();
    	String companyId = body.get("companyId").getAsString();
    	//디스플레이 아이디 리스트
    	JsonArray displayListArray = body.get("displayList").getAsJsonArray();
    	String messageStr = messageFilter(message);
    	//가맹점 채널에 메세지 전송
    	ManageSocketHandler.sendMessageCompanySession(Integer.parseInt(companyId), messageStr);
    	//서버 부하를 줄이기 위한 timer
    	Timer timer = new Timer();
    	TimerTask timerTask = new TimerTask() {

			@Override
			public void run() {
				//선택된 디스플레이 리스트에 메세지 전송
				for(JsonElement o : displayListArray) {
					JsonObject display = o.getAsJsonObject();
					int displayId = display.get("displayId").getAsInt();
					ManageSocketHandler.sendMessageDisplaySession(displayId, messageStr);
					try {
						Thread.sleep(10000);
					} catch (Exception e) {
						// TODO: handle exception
						e.printStackTrace();
					}
				}
				timer.cancel();
			}
		};
		timer.schedule(timerTask, 1000);
    }

    /**
     * @topic TO004
     * @author 김태경
     * @param message
     * @desc 디스플레이 리스트에 테마 업데이트 메세지를 전송한다
     */
    public void sendTheme(JsonObject message) {
    	JsonObject body = message.get("body").getAsJsonObject();
    	//디스플레이 아이디 리스트
    	String companyId = body.get("companyId").getAsString();
    	JsonArray displayListArray = body.get("displayList").getAsJsonArray();
    	String messageStr = messageFilter(message);
    	//가맹점 채널에 메세지 전송
    	ManageSocketHandler.sendMessageCompanySession(Integer.parseInt(companyId), messageStr);
    	//선택된 디스플레이 리스트에 메세지 전송
		for(JsonElement o : displayListArray) {
			JsonObject display = o.getAsJsonObject();
			int displayId = display.get("displayId").getAsInt();
			ManageSocketHandler.sendMessageDisplaySession(displayId, messageStr);
		}
    }

    /**
     * @topic TO009
     * @author 김태경
     * @param message
     * @desc 프론트 콜 , iot 관련 데이터를 소켓과, mqtt 로 전송 한다.
     */
    public void sendManage(JsonObject message) {
    	JsonObject body = message.get("body").getAsJsonObject();
    	String companyId = body.get("companyId").getAsString();
    	String roomId = body.get("roomId").getAsString();
    	String messageStr = messageFilter(message);
    	ManageSocketHandler.sendMessageCompanySession(Integer.parseInt(companyId), messageStr);
    	ManageSocketHandler.sendMessageRoomSession(Integer.parseInt(roomId), messageStr);
    }
    
    public void sendManageMall(JsonObject message) {
    	JsonObject body = message.get("body").getAsJsonObject();
    	String companyId = body.get("companyId").getAsString();
    	String messageStr = messageFilter(message);
    	ManageSocketHandler.sendMessageCompanySession(Integer.parseInt(companyId), messageStr);
    }

    public void sendFront(JsonObject message) {
    	JsonObject body = message.get("body").getAsJsonObject();
    	String companyId = body.get("companyId").getAsString();
    	String roomId = body.get("roomId").getAsString();
    	String messageStr = messageFilter(message);
    	ManageSocketHandler.sendMessageCompanySession(Integer.parseInt(companyId), messageStr);
    	ManageSocketHandler.sendMessageRoomSession(Integer.parseInt(roomId), messageStr);
    }

    public void sendIot(JsonObject message) {
    	JsonObject body = message.get("body").getAsJsonObject();
    	String companyId = body.get("companyId").getAsString();
    	String roomId = body.get("roomId").getAsString();
    	String messageStr = messageFilter(message);
    	ManageSocketHandler.sendMessageCompanySession(Integer.parseInt(companyId), messageStr);
    	ManageSocketHandler.sendMessageRoomSession(Integer.parseInt(roomId), messageStr);
    }

}




