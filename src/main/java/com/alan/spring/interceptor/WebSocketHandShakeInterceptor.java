package com.alan.spring.interceptor;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ListOperations;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.util.StringUtils;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.support.HttpSessionHandshakeInterceptor;

import com.alan.cms.account.vo.AccountAuthVo;
import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.constant.Constant;
import com.alan.cms.display.vo.DisplayAuthVo;
import com.alan.cms.display.vo.DisplayVo;
import com.alan.cms.mobile.vo.MobileAuthVo;
import com.alan.cms.room.vo.RoomVo;
import com.alan.socket.SocketVo;
import com.alan.util.StringTool;

public class WebSocketHandShakeInterceptor extends HttpSessionHandshakeInterceptor {

    @Resource(name="redisTemplateDataBase0")
    private ValueOperations<String, Object> valueOpsDataBase0;

    @Resource(name="redisTemplateDataBase0")
    private HashOperations<String, String, Object> hashOpsDataBase0;

	@Resource(name="redisTemplateDataBase0")
	private ListOperations<String, String> listOpsDataBase0;

    @Resource(name="redisTemplateDataBase2")
    private HashOperations<String, String, Object> hashOpsDataBase2;

    /**
     * @desc 웹소켓 접속 직전 브라우저로 부터 전달받은 sid 값으로 redis 를 뒤저서 로그인 여부를 체크 하고
     * 로그인이 된 회원에 한해서 sid 값을 저장한다.
     */
    @Override
    public boolean beforeHandshake(ServerHttpRequest request, ServerHttpResponse response, WebSocketHandler wsHandler,
            Map<String, Object> attributes) throws Exception {
        // TODO Auto-generated method stub
    	System.out.println("beforeHandshake!!!!!!!!!!!!!");
    	ServletServerHttpRequest servletServerRequest = (ServletServerHttpRequest) request;
        HttpServletRequest servletRequest = servletServerRequest.getServletRequest();
        HashMap<String,String> queryMap = StringTool.getQueryMap(servletRequest.getQueryString());

        if(StringUtils.isEmpty(queryMap)) {
        	return false;
        }

        if(StringUtils.isEmpty(queryMap.get("accessToken")) || StringUtils.isEmpty(queryMap.get("lang"))) {
        	return false;
        }

        Object o = valueOpsDataBase0.get(Constant.AUTH + queryMap.get("accessToken"));

        if(StringUtils.isEmpty(o)) {
        	return false;
        }

        SocketVo socketVo = new SocketVo();

        //관리자
        if(o instanceof AccountAuthVo) {

        	AccountAuthVo accountAuthVo = (AccountAuthVo)o;
        	AccountVo accountVo = (AccountVo)hashOpsDataBase2.get(Constant.REDIS_ACCOUNT_CACHE, String.valueOf(accountAuthVo.getAccountId()));
        	socketVo.setCompanyId(accountVo.getCompanyId());
        	//가맹점 관리자
        	if(accountVo.getCompanyId() != 0 ) {
        		socketVo.setAuthType(Constant.SOCKET_COMPANY_MANAGER);
        	//통합 관리자
        	}else {
        		socketVo.setAuthType(Constant.SOCKET_ROOT_MANAGER);
        	}

        	socketVo.setId(accountVo.getAccountId());

        //디스플레이
        }else if(o instanceof DisplayAuthVo) {

        	DisplayAuthVo displayAuthVo = (DisplayAuthVo)o;
        	DisplayVo displayVo = (DisplayVo)hashOpsDataBase2.get(Constant.REDIS_DISPLAY_CACHE, String.valueOf(displayAuthVo.getDisplayId()));
        	socketVo.setCompanyId(displayVo.getCompanyId()).setRoomId(displayVo.getRoomId());
        	socketVo.setAuthType(Constant.SOCKET_DISPLAY_USER);
        	socketVo.setId(displayVo.getDisplayId());

        //모바일
        }else if(o instanceof MobileAuthVo) {
        	MobileAuthVo mobileAuthVo = (MobileAuthVo)o;
        	RoomVo roomVo = (RoomVo)hashOpsDataBase2.get(Constant.REDIS_ROOM_CACHE, String.valueOf(mobileAuthVo.getRoomId()));
        	socketVo.setCompanyId(roomVo.getCompanyId()).setRoomId(roomVo.getRoomId());
        	socketVo.setAuthType(Constant.SOCKET_MOBILE_USER);

        }else {
        	return false;
        }

        attributes.put("user", socketVo);
        return super.beforeHandshake(request, response, wsHandler, attributes);
    }

    /**
     * @author 김태경
     * @desc 웹소켓 핸드쉐이크 후 호출 메소드
     */
    @Override
    public void afterHandshake(ServerHttpRequest request, ServerHttpResponse response, WebSocketHandler wsHandler,
            Exception ex) {
        // TODO Auto-generated method stub
    	System.out.println("afterHandshake");

        super.afterHandshake(request, response, wsHandler, ex);
    }



}
