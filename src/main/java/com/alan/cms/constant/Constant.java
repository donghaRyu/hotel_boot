package com.alan.cms.constant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Pattern;
public class Constant {

	//관리자 계정 비밀번호 디스플레이 비밀번호 SHA 단방향 암호화 SALT 키
	public static final String SHA_512_SALT						= "ALAN!@#$";

	//관리자 계정 로그인 세션 타임 아웃 설정 시간
	public static final int REDIS_AUTH_ACCOUNT_SESSION_TIMEOUT_MINUTE			= 1440;
	public static final int REDIS_AUTH_ACCOUNT_SESSION_TIMEOUT_SECOND			= REDIS_AUTH_ACCOUNT_SESSION_TIMEOUT_MINUTE * 60;

	//디스플레이 로그인 세션 타임 아웃 설정 시간
	public static final int REDIS_AUTH_DISPLAY_SESSION_TIMEOUT_MINUTE			= 1440;
	public static final int REDIS_AUTH_DISPLAY_SESSION_TIMEOUT_SECOND			= REDIS_AUTH_DISPLAY_SESSION_TIMEOUT_MINUTE * 60;

	//인증된 토큰 redis key 구분자
	public static final String AUTH									= "AUTH:";
	public static final String AUTH_TEMP							= "AUTH:TMP";



	//RSA 암호화 키 발급시 세션에 저장되는 세션 어트리뷰트 공통 키
	public static final String REQUEST_RSA_ATTRIBUTE_KEY		= "RSA_KEY";

	//AJAX, REST API 요청 결과 SUCCESS : 프로세스 성공, FAIL : 프로세스 논리 오류
	public static final String XHR_REQUEST_SUCCESS				= "SUCCESS";
	public static final String XHR_REQUEST_FAIL					= "FAIL";


	public static final String EDIT_TYPE_ADD					= "ADD";
	public static final String EDIT_TYPE_MODIFY					= "MOD";
	public static final String EDIT_TYPE_DELETE					= "DEL";

	//오류 코드
	public static final int ERROR_400							= 400; //(잘못된 요청): 서버가 요청의 구문을 인식하지 못했다.
	public static final int ERROR_401							= 401; //(권한 없음): 이 요청은 인증이 필요하다. 서버는 로그인이 필요한 페이지에 대해 이 요청을 제공할 수 있다. 상태 코드 이름이 권한 없음(Unauthorized)으로 되어 있지만 실제 뜻은 인증 안됨(Unauthenticated)에 더 가깝다.[2]
	public static final int ERROR_402							= 402; //(결제 필요): 이 요청은 결제가 필요합니다.
	public static final int ERROR_403							= 403; //(Forbidden, 금지됨): 서버가 요청을 거부하고 있다. 예를 들자면, 사용자가 리소스에 대한 필요 권한을 갖고 있지 않다. (401은 인증 실패, 403은 인가 실패라고 볼 수 있음)
	public static final int ERROR_404							= 404; //(Not Found, 찾을 수 없음): 서버가 요청한 페이지(Resource)를 찾을 수 없다. 예를 들어 서버에 존재하지 않는 페이지에 대한 요청이 있을 경우 서버는 이 코드를 제공한다.
	public static final int ERROR_405							= 405; //(허용되지 않는 방법): 요청에 지정된 방법을 사용할 수 없다. 예를 들어 POST 방식으로 요청을 받는 서버에 GET 요청을 보내는 경우, 또는 읽기 전용 리소스에 PUT 요청을 보내는 경우에 이 코드를 제공한다.
	public static final int ERROR_406							= 406; //(허용되지 않음): 요청한 페이지가 요청한 콘텐츠 특성으로 응답할 수 없다.
	public static final int ERROR_407							= 407; //(프록시 인증 필요): 이 상태 코드는 401(권한 없음)과 비슷하지만 요청자가 프록시를 사용하여 인증해야 한다. 서버가 이 응답을 표시하면 요청자가 사용할 프록시를 가리키는 것이기도 한다.
	public static final int ERROR_408							= 408; //(요청 시간초과): 서버의 요청 대기가 시간을 초과하였다.
	public static final int ERROR_409							= 409; //(충돌): 서버가 요청을 수행하는 중에 충돌이 발생했다. 서버는 응답할 때 충돌에 대한 정보를 포함해야 한다. 서버는 PUT 요청과 충돌하는 PUT 요청에 대한 응답으로 이 코드를 요청 간 차이점 목록과 함께 표시해야 한다.
	public static final int ERROR_410							= 410; //(사라짐): 서버는 요청한 리소스가 영구적으로 삭제되었을 때 이 응답을 표시한다. 404(찾을 수 없음) 코드와 비슷하며 이전에 있었지만 더 이상 존재하지 않는 리소스에 대해 404 대신 사용하기도 한다. 리소스가 영구적으로 이동된 경우 301을 사용하여 리소스의 새 위치를 지정해야 한다.
	public static final int ERROR_411							= 411; //(길이 필요): 서버는 유효한 콘텐츠 길이 헤더 입력란 없이는 요청을 수락하지 않는다.
	public static final int ERROR_412							= 412; //(사전조건 실패): 서버가 요청자가 요청 시 부과한 사전조건을 만족하지 않는다.
	public static final int ERROR_413							= 413; //(요청 속성이 너무 큼): 요청이 너무 커서 서버가 처리할 수 없다.
	public static final int ERROR_414							= 414; //(요청 URI가 너무 긺): 요청 URI(일반적으로 URL)가 너무 길어 서버가 처리할 수 없다.
	public static final int ERROR_415							= 415; //(지원되지 않는 미디어 유형): 요청이 요청한 페이지에서 지원하지 않는 형식으로 되어 있다.
	public static final int ERROR_416							= 416; //(처리할 수 없는 요청범위): 요청이 페이지에서 처리할 수 없는 범위에 해당되는 경우 서버는 이 상태 코드를 표시한다.
	public static final int ERROR_417							= 417; //(예상 실패): 서버는 Expect 요청 헤더 입력란의 요구사항을 만족할 수 없다.
	public static final int ERROR_418							= 418; //(I'm a teapot, RFC 2324)
	public static final int ERROR_420							= 420; //(Enhance Your Calm, 트위터)
	public static final int ERROR_422							= 422; //(처리할 수 없는 엔티티, WebDAV; RFC 4918)
	public static final int ERROR_423							= 423; //(잠김,WebDAV; RFC 4918): 접근하려는 리소스가 잠겨 있다.
	public static final int ERROR_424							= 424; //(실패된 의존성, WebDAV; RFC 4918)
	public static final int ERROR_425							= 425; //(정렬되지 않은 컬렉션, 인터넷 초안)
	public static final int ERROR_426							= 426; //(업그레이드 필요, RFC 2817): 클라이언트는 업그레이드 헤더 필드에 주어진 프로토콜로 요청을 보내야 한다.
	public static final int ERROR_428							= 428; //(전제조건 필요, RFC 6585)
	public static final int ERROR_429							= 429; //(너무 많은 요청, RFC 6585): 사용자가 일정 시간 동안 너무 많은 요청을 보냈다.
	public static final int ERROR_431							= 431; //(요청 헤더 필드가 너무 큼, RFC 6585)
	public static final int ERROR_444							= 444; //(응답 없음, Nginx)
	public static final int ERROR_449							= 449; //(다시 시도, 마이크로소프트)
	public static final int ERROR_450							= 450; //(윈도 자녀 보호에 의해 차단됨, 마이크로소프트)
	public static final int ERROR_451							= 451; //(법적인 이유로 이용 불가, 인터넷 초안)
	public static final int ERROR_494							= 494; //(요청 헤더가 너무 큼, Nginx)
	public static final int ERROR_495							= 495; //(Cert 오류, Nginx)
	public static final int ERROR_496							= 496; //(Cert 없음, Nginx)
	public static final int ERROR_497							= 497; //(HTTP to HTTPS, Nginx)
	public static final int ERROR_499							= 499; //(클라이언트가 요청을 닫음, Nginx)

	public static final int ERROR_500							= 500; //(내부 서버 오류): 서버에 오류가 발생하여 요청을 수행할 수 없다.
	public static final int ERROR_501							= 501; //(구현되지 않음): 서버에 요청을 수행할 수 있는 기능이 없다. 예를 들어 서버가 요청 메소드를 인식하지 못할 때 이 코드를 표시한다.
	public static final int ERROR_502							= 502; //(Bad Gateway, 불량 게이트웨이): 서버가 게이트웨이나 프록시 역할을 하고 있거나 또는 업스트림 서버에서 잘못된 응답을 받았다.
	public static final int ERROR_503							= 503; //(서비스를 사용할 수 없음): 서버가 오버로드되었거나 유지관리를 위해 다운되었기 때문에 현재 서버를 사용할 수 없다. 이는 대개 일시적인 상태이다.
	public static final int ERROR_504							= 504; //(게이트웨이 시간초과): 서버가 게이트웨이나 프록시 역할을 하고 있거나 또는 업스트림 서버에서 제때 요청을 받지 못했다.
	public static final int ERROR_505							= 505; //(HTTP 버전이 지원되지 않음): 서버가 요청에 사용된 HTTP 프로토콜 버전을 지원하지 않는다.
	public static final int ERROR_506							= 506; //(Variant Also Negotiates, RFC 2295)
	public static final int ERROR_507							= 507; //(용량 부족, WebDAV; RFC 4918)
	public static final int ERROR_508							= 508; //(루프 감지됨, WebDAV; RFC 5842)
	public static final int ERROR_509							= 509; //(대역폭 제한 초과, Apache bw/limited extension)
	public static final int ERROR_510							= 510; //(확장되지 않음, RFC 2774)
	public static final int ERROR_511							= 511; //(네트워크 인증 필요, RFC 6585)
	public static final int ERROR_520							= 520; //(Unknown Error, 알 수 없음)
	public static final int ERROR_598							= 598; //(네트워크 읽기 시간초과 오류, 알 수 없음)
	public static final int ERROR_599							= 599; //(네트워크 연결 시간초과 오류, 알 수 없음)

	//로그인 액션 플래그 0: 로그인, 1: 로그아웃, 2: 세션타임아웃, 3: 중복로그인
	public static final String STATE_TYPE_LOGIN					= "0";
	public static final String STATE_TYPE_LOGOUT				= "1";
	public static final String STATE_TYPE_SESSION_TIMEOUT		= "2";
	public static final String STATE_TYPE_SESSION_DUPLICATED	= "3";

	//접속기기 구분 플래그 0: PC WEB , 1: MOBILE WEB, 2: TAB WEB, 3: 기타
	public static final String SATE_TYPE_PC						= "0";
	public static final String STAE_TYPE_MO						= "1";
	public static final String STAE_TYPE_TA						= "2";
	public static final String STAE_TYPE_ETC					= "3";

	//로그인 상태 플래그  Y : 로그인, N : 로그아웃
	public static final String STATE_LOGIN						= "Y";
	public static final String STATE_LOGOUT						= "N";

	//객실정보 redis 키
	public static final String REDIS_ROOM_CACHE								= "ROOM:CACHE";
	//디스플레이 redis 키
	public static final String REDIS_DISPLAY_CACHE							= "DISPLAY:CACHE";
	//IOT redis 키
	public static final String REDIS_IOT_CACHE								= "IOT:CACHE";

	//메뉴 redis 키
	public static final String REDIS_MENU_CACHE								= "MENU:CACHE";
	//관리자 redis 키
	public static final String REDIS_ACCOUNT_CACHE							= "ACCOUNT:CACHE";

	public static final String REDIS_SENSOR_CASH							= "SENSOR:CASH:";
	public static final String REDIS_CLIENT_NOTI							= "CLIENT:NOTI";
	public static final String REDIS_CLIENT_PUSH							= "CLIENT:PUSH";
	public static final String REDIS_SERVER_PUSH							= "SERVER:PUSH:";
	public static final String REDIS_MQTT_PUSH								= "SERVER:PUSH:MQTT";
	public static final String REDIS_SERVERDAEMON_PUSH						= "SERVER:PUSH:SERVERDAEMON:";

	public static final String REDIS_OPEN_SERVER_IPLIST						= "OPEN:SERVER:IPLIST";

	//클라이언트 -> 서버 토픽
	public static final String TOPIC							= "topic";
	public static final String TOPIC_NOTICE 					= "TO001";
	public static final String TOPIC_E_NOTICE 					= "TO002";
	public static final String TOPIC_RESET 						= "TO003";
	public static final String TOPIC_THEME						= "TO004";
	public static final String TOPIC_IOT						= "TO005";
	public static final String TOPIC_A_LOGIN					= "TO006";
	public static final String TOPIC_A_LOGOUT					= "TO007";
	public static final String TOPIC_PING						= "TO008";
	public static final String TOPIC_MANAGE						= "TO009";
	public static final String TOPIC_FRONT						= "TO010";
	public static final String TOPIC_SHOPPING					= "TO011";

	public static final String SOCKET_ROOT_MANAGER						= "ROOT_MANAGER";
	public static final String SOCKET_COMPANY_MANAGER					= "COMPANY_MANAGER";
	public static final String SOCKET_DISPLAY_USER						= "DISPLAY_USER";
	public static final String SOCKET_MOBILE_USER						= "MOBILE_USER";


	//정규식 제약조건
	public static final String ID_REGULAR_EXPRESSTION 				= "^[a-zA-Z0-9_]{4,20}$";       //a~z 또는 A~Z 또는 0~9 _ 입력 가능 하고 4~20글자
	public static final String PW_REGULAR_EXPRESSTION				= "^.*(?=^.{8,20}$)(?=.*\\d)(?=.*[a-zA-Z])(?=.*[!@#$%^&+=]).*$";
	public static final String NAME_REGULAR_EXPRESSTION				= "^[가-힣]{2,4}$";
	public static final String NICKNAME_REGULAR_EXPRESSTION 		= "^[0-9a-zA-Z가-힣]{1,20}$";
	public static final String BIRTH_REGULAR_EXPRESSTION			= "^(19|20)\\d{2}(0[1-9]|1[012])(0[1-9]|[12][0-9]|3[0-1])$";
	public static final String TEL_REGULAR_EXPRESSTION				= "^\\d{2,3}-\\d{3,4}-\\d{4}$";
	public static final String HP_REGULAR_EXPRESSTION				= "^01([0|1|6|7|8|9]?)-([0-9]{3,4})-([0-9]{4})$";
	public static final String EMAIL_REGULAR_EXPRESSTION			= "^[0-9a-zA-Z]([-_\\.]?[0-9a-zA-Z])*@[0-9a-zA-Z]([-_\\.]?[0-9a-zA-Z])*\\.[a-zA-Z]{2,3}$";
	public static final String BIZNAME_REGULAR_EXPRESSTION 			= "^[0-9a-zA-Z가-힣]{1,20}$";
	public static final String BIZCEONAME_REGULAR_EXPRESSTION 		= "^[가-힣]{2,4}$";
	public static final String BIZNO_REGULAR_EXPRESSTION			= "([0-9]{3})-([0-9]{2})-([0-9]{5})";
	public static final String ZIPCODE_REGULAR_EXPRESSTION			= "^[0-9]{5,6}$";
	public static final String ADDRESS_REGULAR_EXPRESSTION			= "^[0-9a-zA-Z가-힣\\s]{1,50}$";
	public static final String ADDRESS_DETAIL_REGULAR_EXPRESSTION	= "^[0-9a-zA-Z가-힣\\s]{1,50}$";
	public static final String BIZTELNO_REGULAR_EXPRESSTION			= "^\\d{2,3}-\\d{3,4}-\\d{4}$";
	public static final String SELLCODE_REGULAR_EXPRESSTION			= "^[0-9a-zA-Z]{1,70}$";
	public static final String SPACE_REGULAR_EXPRESSTION			= "\\s/g";
	public static final String ONE_NUMBER_REGULAR_EXPRESSTION		= "^[0-9]{1}";
	public static final String BANK_OWNER_EXPRESSTION				= "^[가-힣]{2,4}$";
	public static final String BANK_NAME_EXPRESSTION				= "^[a-zA-Z가-힣]{2,10}$";
	public static final String BANK_NO_EXPRESSTION					= "^[0-9]{5,30}";
	public static final String BIZ_TYPE_EXPRESSTION					= "^[가-힣]{1,10}$";
	public static final String BIZ_CONDITION_EXPRESSTION			= "^[가-힣]{1,10}$";
	public static final String BIZ_CATEGORY_EXPRESSTION				= "^[가-힣]{1,10}$";
	public static final String LEAVE_REASON_EXPRESSTION				= "^[0-9a-zA-Z가-힣\\s]{1,100}$";
	public static final String IP_REASON_EXPRESSTION				= "^(1|2)?\\d?\\d([.](1|2)?\\d?\\d){3}$";
	public static final String SUPPORT_TYPE_REGULAR_EXPRESSTION		= "^[0-9]{1,2}";
	public static final String EMONEY_CHARGE_AMOUNT_REGULAR_EXPRESSTION		= "^[0-9]{5,9}";



	public static final String NUMBER_EXPRESSION					= "^[0-9]*$";
	public static final String IMAGE_EXPRESSION						= "([^\\s]+(\\.(?i)(jpg|png|gif|jpeg))$)";


	public static final String PRICE_EXPRESSION					= "^\\d{1,8}$";
	public static final String DATE_EXPRESSION					= "^(19|20)\\d{2}-?(0[1-9]|1[012])-?(0[1-9]|[12][0-9]|3[0-1])$";
	public static final String ITEM_CATEGORY1_EXPRESSION		= "^C[0-9]{2}";
	public static final String ITEM_CATEGORY2_EXPRESSION		= "^C[0-9]{4}";

	public static final int ACCOUNT_TYPE_SYSUSER = 1;
	public static final int ACCOUNT_TYPE_COMPANY_USER = 2;

	public static String serverUuid = "default";

	public static ArrayList<HashMap<String,Object>> LIVE_SEARCH_RANK = new ArrayList<HashMap<String,Object>>();

	/**
	 * 문자열 자바스크립트 정규식 검사
	 * @param o
	 * @param regex
	 * @return
	 */
	public static boolean getRegexMatchResultOfString(Object o , String regex) {
		if(o instanceof String) {
	        if(Pattern.matches(regex, (String)o)){
	            return true;
	        }else{
	        	return false;
	        }

		}else {
			return false;
		}
	}
}
