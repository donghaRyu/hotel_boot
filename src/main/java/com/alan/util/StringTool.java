package com.alan.util;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.UUID;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.mobile.device.Device;
import org.springframework.mobile.device.DeviceUtils;
import org.springframework.util.StringUtils;

import com.alan.cms.account.vo.AccountVo;
import com.alan.cms.constant.Constant;

public class StringTool {

	@Autowired
	MessageSource messageSource;

	/**
	 * 현재 날짜를 포맷형식에 맞게 반환
	 * @param format
	 * @return
	 */
	public static String getNowDate(String format){
		Calendar cal = Calendar.getInstance();
		SimpleDateFormat sd = new SimpleDateFormat(format);
		return sd.format(cal.getTime());
	}

	/**
	 * 현재 날짜에 num합산 후 반환
	 * @param date	계산할 날짜
	 * @param ymd	계산구분(y:년 m:월 d:일)
	 * @param num	계산할 값
	 * @return
	 */
	public static String getDateCalculate(String date, String ymd, int num){
		DateFormat df = new SimpleDateFormat("yyyy-MM-dd");
		Calendar cal = Calendar.getInstance();
	    try {
	        Date dt = df.parse(date);
	        cal.setTime(dt);
	        if(ymd.equals("y")) {
	        	cal.add(Calendar.YEAR, num);
	        }else if(ymd.equals("m")) {
	        	cal.add(Calendar.MONTH, num);
	        }else if(ymd.equals("d")) {
	        	cal.add(Calendar.DATE, num);
	        }else {
	        	cal.add(Calendar.DATE, num);
	        }
	    } catch (ParseException e) {
	        e.printStackTrace();
	    }
	    return df.format(cal.getTime());
	}

	/**
	 * 랜덤이름 생성
	 * @return
	 */
	public static String getUuid() {
		return UUID.randomUUID().toString().replaceAll("-", "");
	}

	/**
	 * IP가져오기
	 * @param request
	 * @return
	 */
	public static String getClientIp(HttpServletRequest request){
		String clientIp = request.getHeader("X-FORWARDED-FOR");

		if (clientIp == null || clientIp.length() == 0 || clientIp.equalsIgnoreCase("unknown")) {
			clientIp = request.getHeader("Proxy-Client-IP");
		}
		if (clientIp == null || clientIp.length() == 0 || clientIp.equalsIgnoreCase("unknown")) {
			clientIp = request.getRemoteAddr();
		}
		return clientIp;
	}


	/**
	 * 접속 기기 정보 가져오기 1:pc, 2:mo, 3ta
	 * @param request
	 * @return
	 */
	public static String detectDevice(HttpServletRequest request) {
        Device device = DeviceUtils.getCurrentDevice(request);
        String deviceType = Constant.SATE_TYPE_PC;
        if (device != null) {
        	if (device.isNormal()) {
                deviceType = Constant.SATE_TYPE_PC;
            } else if (device.isMobile()) {
                deviceType = Constant.STAE_TYPE_MO;
            } else if (device.isTablet()) {
                deviceType = Constant.STAE_TYPE_TA;
            }else {
            	deviceType = Constant.STAE_TYPE_ETC;
            }
        }
        return deviceType;
    }

	/**
	 * 요청 파라미터 확인(콘솔)
	 * @param req
	 * @throws Exception
	 */
	public static void requestConsoleViewer (HttpServletRequest req) throws Exception{
		Enumeration params = req.getParameterNames();
		while (params.hasMoreElements()){
		    String name = (String)params.nextElement();
		    System.out.println(name + " : " +req.getParameter(name));
		}
	}

	/**
	 * 맵 객체 확인(콘솔)
	 * @param map
	 * @throws Exception
	 */
	public static void HashMapConsoleViewer (HashMap<String,Object> map) throws Exception{

		if(!StringUtils.isEmpty(map)) {
			for(String key : map.keySet()){
				System.out.println(key + " : " + map.get(key));
	        }
		}else{
			System.out.println("Object is null");
		}
	}

	/**
	 * 줄바꿈 변경
	 * @param str
	 * @return
	 */
	public static String getLineCharacterReplace(String str){
		str = str.replace("\r\n", "<br>");
		str = str.replace("\n", "<br>");
		return str;
	}

	/**
	 * redis 로그인 세션키 생성
	 * @param sid
	 * @param accountVo
	 * @return
	 */
	public static String makeRedisUserSessionKey(String sid, AccountVo accountVo) {
		return "USER_" + sid + "@" + String.valueOf(accountVo.getAccount());
	}

	/**
	 * @author 김태경
	 * @param request
	 * @return
	 * @desc request 를 받아서 브라저 종류를 리턴한다.
	 */
	public static String getBrowser(HttpServletRequest request) {
        String header =request.getHeader("User-Agent");
        if (header.contains("MSIE")) {
        	return "MSIE";
        } else if(header.contains("Chrome")) {
        	return "Chrome";
        } else if(header.contains("Opera")) {
        	return "Opera";
        }
        return "Firefox";
	}

	public static String getServerIp() throws Exception{
		InetAddress inetAddress = InetAddress.getLocalHost();
    	return inetAddress.getHostAddress();
	}

	/**
	 * @author 정지원
	 * @param query
	 * @return
	 * @desc url QueryString을 HashMap으로 return
	 */
	public static HashMap<String,String> getQueryMap(String query){
		String[] params = query.split("&");
		HashMap<String, String> resultMap = new HashMap<String, String>();
		try {
			for(String param : params) {
				String key = param.split("=")[0];
				String value = param.split("=")[1];
				resultMap.put(key,value);
			}

		} catch (Exception e) {
			resultMap.put("error","error");
		}
		return resultMap;
	}

	public static String getLocalServerIp(){
		try
		{
		    for (Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces(); en.hasMoreElements();)
		    {
		        NetworkInterface intf = en.nextElement();
		        for (Enumeration<InetAddress> enumIpAddr = intf.getInetAddresses(); enumIpAddr.hasMoreElements();)
		        {
		            InetAddress inetAddress = enumIpAddr.nextElement();
		            if (!inetAddress.isLoopbackAddress() && !inetAddress.isLinkLocalAddress() && inetAddress.isSiteLocalAddress())
		            {
		            	return inetAddress.getHostAddress().toString();
		            }
		        }
		    }
		}
		catch (SocketException ex) {}
		return null;
	}
}
