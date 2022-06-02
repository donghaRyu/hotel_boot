package com.alan.util;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Base64;
import java.util.HashMap;

import javax.crypto.Cipher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public class RSASecureUtil2 {

	private static String RSA_WEB_KEY 	= "RSA_KEY"; 			// 개인키 session key
	//private static String RSA_INSTANCE 	= "RSA"; 				// rsa transformation
	private static String RSA_INSTANCE 	= "RSA";

	private static int RSA_BIT			= 2048;					// bit size

    /**
     * rsa 복호화
     *
     * @param privateKey
     * @param securedValue
     * @return
     * @throws Exception
     */
	public static String decryptRsa(HttpServletRequest req,String securedValue) throws Exception {
    	HttpSession session = req.getSession();
    	PrivateKey privateKey = (PrivateKey) session.getAttribute(RSA_WEB_KEY);
        Cipher cipher = Cipher.getInstance(RSA_INSTANCE);
        byte[] byteEncrypted = Base64.getDecoder().decode(securedValue.getBytes("UTF-8"));
        cipher.init(Cipher.DECRYPT_MODE, privateKey);
        byte[] decryptedBytes = cipher.doFinal(byteEncrypted);
        String decryptedValue = new String(decryptedBytes, "utf-8"); // 문자 인코딩 주의.
        return decryptedValue;
    }

	/**
     * rsa 공개키, 개인키 생성
     *
     * @param request
     */
    public static HashMap<String,Object> initRsa(HttpServletRequest request) {
        HttpSession session = request.getSession();
        HashMap<String,Object> data = new HashMap<String,Object>();
        KeyPairGenerator generator;
        try {
            generator = KeyPairGenerator.getInstance(RSA_INSTANCE);
            generator.initialize(RSA_BIT);
            KeyPair keyPair = generator.genKeyPair();
            PublicKey publicKey = keyPair.getPublic();
            PrivateKey privateKey = keyPair.getPrivate();
            String publicKeyText =  Base64.getEncoder().encodeToString(publicKey.getEncoded());
            session.setAttribute(RSA_WEB_KEY, privateKey); // session에 RSA 개인키를 세션에 저장
            data.put("publickey", publicKeyText);
            data.put("cipherType", RSA_INSTANCE);
            data.put("bit", RSA_BIT);
        } catch (Exception e) {
            // TODO Auto-generated catch block
        	e.printStackTrace();
        }
        return data;
    }

    /**
     * rsa 세션에서 개인키 파기
     * @param request
     */
    public static void destroyRsa(HttpServletRequest request) {
    	HttpSession session = request.getSession();
        PrivateKey key = (PrivateKey) session.getAttribute(RSA_WEB_KEY);
        if (key != null) { // 기존 key 파기
            session.removeAttribute(RSA_WEB_KEY);
        }
    }
}
