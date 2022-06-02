package com.alan.cms.listener;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import com.alan.cms.account.service.AccountServiceImpl;
import com.alan.cms.code.service.CodeServiceImpl;
import com.alan.cms.constant.Constant;
import com.alan.cms.display.service.DisplayServiceImpl;
import com.alan.cms.iot.service.IotServiceImpl;
import com.alan.cms.menu.service.MenuServiceImpl;
import com.alan.cms.room.service.RoomServiceImpl;
import com.alan.util.StringTool;

@Service
public class SpringContextListener implements ApplicationListener<ContextClosedEvent>, InitializingBean, DisposableBean {

	@Resource(name="redisTemplateDataBase1")
	private HashOperations<String, String, Object> hashOpsDataBase1;

	@Resource(name="redisTemplateDataBase3")
	private ValueOperations<String, Object> valueOpsDataBase3;

	@Autowired
	RoomServiceImpl roomService;

	@Autowired
	MenuServiceImpl menuService;

	@Autowired
	AccountServiceImpl accountService;


	@Autowired
	CodeServiceImpl codeService;

	@Autowired
	DisplayServiceImpl displayService;

	@Autowired
	IotServiceImpl iotService;

	/**
	 * @author 김태경
	 * @desc 스프링 컨텍스트 초기화후 실행되며 자기 서버의 메세지 관련 redis 데이터를 정리 한다. (기본 정상 종료시 onApplicationEvent 에서 정리, 강제 종료 되었을때 init 에서 정리)
	 */
@SuppressWarnings("unchecked")
	@PostConstruct
    private void init() {
        System.out.println("#################### SpringContextListener init ######################");
    }
    /**
     * @author 김태경
     * @desc 스프링 컨텍스트 초기화후 @PostConstruct  init 메소드 실행 후 실행.
     */
    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println("################### afterPropertiesSet ########################");
        try{
        	Constant.serverUuid = StringTool.getLocalServerIp();
    		//현재 서버 정보 등재
    		hashOpsDataBase1.put(Constant.REDIS_OPEN_SERVER_IPLIST, Constant.serverUuid, Constant.serverUuid);

//			메세지 서버 체크 (미사용)
//    		Set<String> keys = valueOpsDataBase3.getOperations().keys("SERVER:" + Constant.serverUuid + ":*");
//    		Iterator<String> iter = keys.iterator();
//    		while(iter.hasNext()) {
//    			valueOpsDataBase3.getOperations().delete(iter.next());
//    			System.out.println(iter.next());
//    		}

    		//룸정보 캐싱
            roomService.roomCacheUpdate();
            //디스플레이 정보 캐싱
            displayService.displayCacheUpdate();
            //메뉴 캐싱
            menuService.menuCacheUpdate();
            //관리자 정보 캐싱
            accountService.displayCacheUpdate();

        }catch (Exception e) {
			e.printStackTrace();
		}
    }
	/**
	 * @author 김태경
	 * @desc 서버 성상 종료시 처음 호출
	 */
    @Override
    public void onApplicationEvent(ContextClosedEvent event) {

        System.out.println("#################### ContextClosedEvent ##########################");
        try{
        	//현재 서버 아이피 모두 삭제
        	hashOpsDataBase1.delete(Constant.REDIS_OPEN_SERVER_IPLIST, Constant.serverUuid);
        }catch (Exception e) {
			e.printStackTrace();
		}
    }
    /**
     * @author 김태경
     * @desc 서버 정상 종료시 마지막에 호출
     */
    @Override
    public void destroy() throws Exception {
        System.out.println("################### destroy #######################");
    }



}
