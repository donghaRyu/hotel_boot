package com.alan.socket;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ListOperations;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.util.StringUtils;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import com.alan.cms.company.dao.CompanyDao;
import com.alan.cms.constant.Constant;
import com.alan.cms.manage.service.ManageServiceImpl;
import com.alan.cms.room.dao.RoomDao;
import com.alan.servlet.listener.PushDaemonWebAppListener;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;

public class ManageSocketHandler extends TextWebSocketHandler implements InitializingBean{

	private static final Logger logger = LoggerFactory.getLogger(ManageSocketHandler.class);


	@Autowired
	ManageServiceImpl manageService;

	@Autowired
	RoomDao roomDao;

	@Autowired
	CompanyDao companyDao;

	@Resource(name="redisTemplateDataBase0")
	private ValueOperations<String, Object> valueOpsDataBase0;

	@Resource(name="redisTemplateDataBase0")
	private HashOperations<String, String, Object> hashOpsDataBase0;

	@Resource(name="redisTemplateDataBase2")
	private HashOperations<String, String, Object> hashOpsDataBase2;

	@Resource(name="redisTemplateDataBase1")
	private ListOperations<String, String> listOpsDataBase1;

	@Resource(name="redisTemplateDataBase3")
	private ValueOperations<String, Object> valueOpsDataBase3;


	@Autowired
	MessageSource messageSource;

    //key 소켓아이디 value 웹소켓객체
    public static HashMap<String,WebSocketSession> allsessionMap = new HashMap<String,WebSocketSession>();

    //key 소켓아이디 value 접속자 정보 객체
    public static HashMap<String,SocketVo> allSessionVoMap = new HashMap<String,SocketVo>();

    //key 가맹점아이디 value 소켓아이디 리스트
    public static HashMap<String,ArrayList<String>> companySessionIdMap = new HashMap<String,ArrayList<String>>();

    //key 룸아이디 value 소켓아이디리스트
    public static HashMap<String,ArrayList<String>> roomSessionIdMap = new HashMap<String,ArrayList<String>>();

    //key 디스플레이아이디 value 소켓아이디
    public static HashMap<String,String> displaySessinoIdMap = new HashMap<String,String>();

    public ManageSocketHandler (){
    	super();
    	System.out.println("create SocketHandler instance!");
    }

    /**
     * @author 김태경
     * @desc 클라이언트 소켓 연결 해제된 후 호출 됨.
     */
    @Override
    public void afterConnectionClosed(WebSocketSession session,CloseStatus status) throws Exception {
    	System.out.println("afterConnectionClosed");
//		메세지 서버 체크 (미사용)
//    	SocketVo socketVo = allSessionVoMap.get(session.getId());
//    	if(socketVo.getAuthType().equals(Constant.SOCKET_ROOT_MANAGER) || socketVo.getAuthType().equals(Constant.SOCKET_COMPANY_MANAGER)) {
//    		if(socketVo.getCompanyId() != 0) {
//    			valueOpsDataBase3.increment("SERVER:" + Constant.serverUuid + ":" + socketVo.getCompanyId(), -1);
//    		}
//    	}
//
//    	if(socketVo.getAuthType().equals(Constant.SOCKET_DISPLAY_USER) || socketVo.getAuthType().equals(Constant.SOCKET_MOBILE_USER)) {
//    		if(socketVo.getCompanyId() != 0 && socketVo.getRoomId() != 0) {
//    			valueOpsDataBase3.increment("SERVER:" + Constant.serverUuid + ":" + socketVo.getCompanyId() + ":" + socketVo.getRoomId(), -1);
//    		}
//    	}
    	System.out.println("afterConnectionClosed");

    	companySessionIdMap.values().forEach((value) -> value.remove(session.getId()));
    	roomSessionIdMap.values().forEach((value) -> value.remove(session.getId()));
    	displaySessinoIdMap.values().removeAll(Collections.singleton(session.getId()));
    	allsessionMap.remove(session.getId());
    	allSessionVoMap.remove(session.getId());

    	printWebSocketSessionList();

    	super.afterConnectionClosed(session, status);

    }

    /**
     * @author 김태경
     * @desc 클라이언트 소켓 연결 완료된 후 호출 됨. 현재 서버의 아이피
     */
    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
    	System.out.println("afterConnectionEstablished");
    	SocketVo user = (SocketVo)session.getAttributes().get("user");
    	allsessionMap.put(session.getId(), session);
    	allSessionVoMap.put(session.getId(), user);

    	switch (user.getAuthType()) {
		case Constant.SOCKET_ROOT_MANAGER:

			break;
		case Constant.SOCKET_COMPANY_MANAGER:
//			메세지 서버 체크 (미사용)
//			valueOpsDataBase3.increment("SERVER:" + Constant.serverUuid + ":" + user.getCompanyId(), 1);
			if(StringUtils.isEmpty(companySessionIdMap.get(String.valueOf(user.getCompanyId())))) {
    			companySessionIdMap.put(String.valueOf(user.getCompanyId()), new ArrayList<String>());
        	}
    		companySessionIdMap.get(String.valueOf(user.getCompanyId())).add(session.getId());
    		printWebSocketSessionList();
			break;
		case Constant.SOCKET_DISPLAY_USER:
//			메세지 서버 체크 (미사용)
//			valueOpsDataBase3.increment("SERVER:" + Constant.serverUuid + ":" + user.getCompanyId() + ":" + user.getRoomId(), 1);
    		if(StringUtils.isEmpty(roomSessionIdMap.get(String.valueOf(user.getRoomId())))) {
    			roomSessionIdMap.put(String.valueOf(user.getRoomId()), new ArrayList<String>());
    		}
    		roomSessionIdMap.get(String.valueOf(user.getRoomId())).add(session.getId());
    		displaySessinoIdMap.put(String.valueOf(user.getId()), session.getId());
    		printWebSocketSessionList();
			break;
		case Constant.SOCKET_MOBILE_USER:
//			메세지 서버 체크 (미사용)
//			valueOpsDataBase3.increment("SERVER:" + Constant.serverUuid + ":" + user.getCompanyId() + ":" + user.getRoomId(), 1);
    		if(StringUtils.isEmpty(roomSessionIdMap.get(String.valueOf(user.getRoomId())))) {
    			roomSessionIdMap.put(String.valueOf(user.getRoomId()), new ArrayList<String>());
    		}
    		roomSessionIdMap.get(String.valueOf(user.getRoomId())).add(session.getId());
    		displaySessinoIdMap.put(String.valueOf(user.getId()), session.getId());
    		printWebSocketSessionList();
			break;
		default:
			break;
		}

    	super.afterConnectionEstablished(session);
    }

    /**
     * @author 김태경
     * @desc 클라이언트 소켓 메세지 수신시 호출 됨.
     */
    @Override
    public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {
    	System.out.println("handleMessage");
    	Gson gson = new Gson();
		String json = (String)message.getPayload();
		System.out.println(json);

		JsonObject receiveMessageObject = gson.fromJson(json, new TypeToken<JsonObject>(){}.getType());
		JsonObject header = receiveMessageObject.get("header").getAsJsonObject();
		JsonObject body = receiveMessageObject.get("body").getAsJsonObject();
		SocketVo socketVo = allSessionVoMap.get(session.getId());

		//토큰 체크
		Object o = valueOpsDataBase0.get(Constant.AUTH + header.get("accessToken").getAsString());
		if(StringUtils.isEmpty(o)){
			session.close(CloseStatus.SESSION_NOT_RELIABLE);
			return;
		}

		String jsonString = gson.toJson(socketVo);
		JsonObject publisher = new JsonParser().parse(jsonString).getAsJsonObject();
		body.add("publisher", publisher);

		String topic = header.get("topic").getAsString();

		if(topic.equals(Constant.TOPIC_A_LOGIN)) {
			String sessionId = session.getId();
	    	String companyId = body.get("companyId").getAsString();
//			메세지 서버 체크 (미사용)
//	    	valueOpsDataBase3.increment("SERVER:" + Constant.serverUuid + ":" + companyId, 1);
	    	socketVo.setCompanyId(Integer.parseInt(companyId));
	    	//채널 생성
	    	if(StringUtils.isEmpty(ManageSocketHandler.companySessionIdMap.get(companyId))) {
	    		ManageSocketHandler.companySessionIdMap.put(companyId, new ArrayList<String>());
	    	}
	    	//가맹점 소켓 리스트에 추가
	    	if(!ManageSocketHandler.companySessionIdMap.get(companyId).contains(sessionId)) {
	    		ManageSocketHandler.companySessionIdMap.get(companyId).add(sessionId);
	    	}

	    	printWebSocketSessionList();

	    	listOpsDataBase1.leftPush(Constant.REDIS_CLIENT_PUSH, receiveMessageObject.toString());
		}else if(topic.equals(Constant.TOPIC_A_LOGOUT)) {
			String sessionId = session.getId();
	    	String companyId = body.get("companyId").getAsString();
//			메세지 서버 체크 (미사용)
//	    	valueOpsDataBase3.increment("SERVER:" + Constant.serverUuid + ":" + companyId, -1);
	    	socketVo.setCompanyId(0);
	    	//채널 생성
	    	if(StringUtils.isEmpty(ManageSocketHandler.companySessionIdMap.get(companyId))) {
	    		ManageSocketHandler.companySessionIdMap.put(companyId, new ArrayList<String>());
	    	}
	    	//가맹점 소켓 리스트에서 삭제
	    	if(ManageSocketHandler.companySessionIdMap.get(String.valueOf(companyId)).contains(sessionId)) {
	    		ManageSocketHandler.companySessionIdMap.get(String.valueOf(companyId)).remove(sessionId);
	    	}

	    	printWebSocketSessionList();

	    	listOpsDataBase1.leftPush(Constant.REDIS_CLIENT_PUSH, receiveMessageObject.toString());
	    	String messageStr = PushDaemonWebAppListener.messageFilter(receiveMessageObject);
	    	ManageSocketHandler.sendMessage(ManageSocketHandler.allsessionMap.get(sessionId), messageStr);
		}else if(topic.equals(Constant.TOPIC_MANAGE)){
			listOpsDataBase1.leftPush(Constant.REDIS_CLIENT_PUSH, receiveMessageObject.toString());
			//mqtt 플래그
			if(true) {
				String messageStr = PushDaemonWebAppListener.messageFilter(receiveMessageObject);
				listOpsDataBase1.leftPush(Constant.REDIS_MQTT_PUSH, messageStr);
			}
		}else if(topic.equals(Constant.TOPIC_IOT) || topic.equals(Constant.TOPIC_FRONT)) {
			//디스플레이 또는 모바일 APP 에서 요청시 토큰만 받기때문에
			body.addProperty("companyId", String.valueOf(socketVo.getCompanyId()));
			body.addProperty("roomId", String.valueOf(socketVo.getRoomId()));

			listOpsDataBase1.leftPush(Constant.REDIS_CLIENT_PUSH, receiveMessageObject.toString());
			//mqtt 플래그
			if(true) {
				//관리자 프론트콜 iot mqtt 데몬 데이터 전송
				String messageStr = PushDaemonWebAppListener.messageFilter(receiveMessageObject);
				listOpsDataBase1.leftPush(Constant.REDIS_MQTT_PUSH, messageStr);
			}
		}else {
			listOpsDataBase1.leftPush(Constant.REDIS_CLIENT_PUSH, receiveMessageObject.toString());
		}

		super.handleMessage(session, message);
    }


    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) throws Exception {
    	System.out.println("handleTransportError");
    	exception.printStackTrace();
    }



    @Override
    public boolean supportsPartialMessages() {
    	System.out.println("supportsPartialMessages");
    	return super.supportsPartialMessages();
    }

    /**
     * 모든 접속 클라이언트에게 메세지 전송
     * @param message
     */
    public static void sendMessageAllSession (String message){
    	allsessionMap.forEach((sessionId, session) -> {
    		if (session.isOpen()){
    			try{
    				session.sendMessage(new TextMessage(message));
    			}catch (Exception ignored){
    				System.out.println("fail to send message!");
    			}
    		}else {
    			System.out.println("session Close!!");
    		}
        });
    }

    /**
     * @author 김태경
     * @param companyId
     * @param message
     * @desc 가맹점 채널에 메세지 전송 (관리자)
     */
    public static void sendMessageCompanySession (int companyId,String message) {
    	ArrayList<String> companySessionIds = companySessionIdMap.get(String.valueOf(companyId));
    	if(!StringUtils.isEmpty(companySessionIds) && companySessionIds.size() > 0) {
    		System.out.println(companySessionIds.toString());
    		companySessionIds.forEach((sessionId) -> {
    			System.out.println("sessionId >> " + sessionId);
    			WebSocketSession session = allsessionMap.get(sessionId);
    			if(session != null) {
    				sendMessage(session,message);
    			}
    		});
    	}
    }

    /**
     * @author 김태경
     * @param roomId
     * @param message
     * @desc 객실 채널에 메세지 전송 (객실에 디스플레이)
     */
    public static void sendMessageRoomSession (int roomId, String message) {
    	ArrayList<String> roomSessionIds = roomSessionIdMap.get(String.valueOf(roomId));
    	if(!StringUtils.isEmpty(roomSessionIds) && roomSessionIds.size() > 0) {
    		System.out.println(roomSessionIds.toString());
    		if(!StringUtils.isEmpty(roomSessionIds)) {
    			roomSessionIds.forEach((sessionId) -> {
    				System.out.println("sessionId >> " + sessionId);
        			WebSocketSession session = allsessionMap.get(sessionId);
        			if(session != null) {
        				sendMessage(session,message);
        			}
    			});
    		}
    	}
    }

    /**
     * @author 김태경
     * @param displayId
     * @param message
     * @desc 하나의 디스플레이에 전송
     */
    public static void sendMessageDisplaySession (int displayId, String message) {
    	if(!StringUtils.isEmpty(displaySessinoIdMap.get(String.valueOf(displayId)))) {
    		String sessionId = displaySessinoIdMap.get(String.valueOf(displayId));
    		System.out.println(sessionId);
    		WebSocketSession session = allsessionMap.get(sessionId);
    		if(session != null) {
    			sendMessage(session,message);
    		}
    	}
    }

    /**
     * 특정 접속 클라이언트에게 메세지 전송
     * @param session
     * @param message
     */
    public static void sendMessage (WebSocketSession session, String message){
		if (session.isOpen()){
			try{
				session.sendMessage(new TextMessage(message));
			}catch (Exception ignored){
				System.out.println("fail to send message!");
			}
		}
    }



    /**
     * 기본 핑
     */
    @Override
    public void afterPropertiesSet() throws Exception {
    	System.out.println("afterPropertiesSet()     server.... start!!");
    	Thread thread = new Thread(){
    		int i=0;
    		@Override
    		public void run() {
    			while (true){
    				try {
    					JsonObject messageObject = new JsonObject();
    					JsonObject header = new JsonObject();
    					JsonObject body = new JsonObject();
    					header.addProperty(Constant.TOPIC, Constant.TOPIC_PING);
    					messageObject.add("header", header);
    					messageObject.add("body", body);
    					sendMessageAllSession (messageObject.toString());
    					Thread.sleep(10000);
    				} catch (InterruptedException e) {
    					e.printStackTrace();
    					//break;
    				}
    			}
    		}
    	};
    	thread.start();
    }

    public void printWebSocketSessionList() {

    	if(!allsessionMap.isEmpty()) {
    		System.out.println("======================= allsessionMap =========================");
    		Iterator<String> keys = allsessionMap.keySet().iterator();
        	while ( keys.hasNext() ) {
        	    String key = keys.next();
        	    System.out.println("소켓아이디: " + key +" / 소켓객체 : " + allsessionMap.get(key).toString());
        	}
        	System.out.println("======================= allsessionMap =========================");
    	}

    	if(!allSessionVoMap.isEmpty()) {
    		System.out.println("=====================  allSessionVoMap ========================");
    		Iterator<String> keys = allSessionVoMap.keySet().iterator();
        	while ( keys.hasNext() ) {
        	    String key = keys.next();
        	    SocketVo socketVo = allSessionVoMap.get(key);
        	    System.out.println("소켓아이디: " + key +" / 소켓VO 객체 : " + socketVo.getAuthType() + "/" + socketVo.getCompanyId() + "/" + socketVo.getId() + "/" + socketVo.getRoomId());
        	}
        	System.out.println("====================== allSessionVoMap ========================");
    	}

    	if(!companySessionIdMap.isEmpty()) {
    		System.out.println("==================== companySessionIdMap ======================");
    		Iterator<String> keys = companySessionIdMap.keySet().iterator();
        	while ( keys.hasNext() ) {
        	    String key = keys.next();
        	    ArrayList<String> companySessionList = companySessionIdMap.get(key);
        	    System.out.println("가맹점 채널 가맹점 아이디 : " + key + " / "  + companySessionList != null ? companySessionList.toString() : "");
        	}
        	System.out.println("==================== companySessionIdMap ======================");
    	}

    	if(!roomSessionIdMap.isEmpty()) {
    		System.out.println("==================== roomSessionIdMap =========================");
    		Iterator<String> keys = roomSessionIdMap.keySet().iterator();
        	while ( keys.hasNext() ) {
        	    String key = keys.next();
        	    ArrayList<String> roomSessionList = roomSessionIdMap.get(key);
        	    System.out.println("객실 채널 객실 아이디 : " + key);
        	    System.out.println("객실 채널 객실 아이디 : " + key + " / " + roomSessionList != null ? roomSessionList.toString() : "");
        	}
        	System.out.println("==================== roomSessionIdMap =========================");
    	}

    	if(!displaySessinoIdMap.isEmpty()) {
    		System.out.println("==================== displaySessinoIdMap ======================");
    		Iterator<String> keys = displaySessinoIdMap.keySet().iterator();
        	while ( keys.hasNext() ) {
        		String key = keys.next();
        	    System.out.println("디스플레이 아이디 : " + key + " / " + "디스플레이 세션 아이디 : " + displaySessinoIdMap.get(key));
        	}
        	System.out.println("==================== displaySessinoIdMap ======================");
    	}


    }
}
