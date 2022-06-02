package com.alan.util;

import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.binary.Base64;

public class AES256SecureUtil {

	private static String key = "tkskdlek456238~!#!#$%^$%^";
    private String iv;
    private Key keySpec;

    /**
     * @author 김태경
     * @desc 초기화 생성자 함수 전역에 설정된 key 값으로 필요 변수 값들 초기화
     * @throws UnsupportedEncodingException
     */
    public AES256SecureUtil() throws UnsupportedEncodingException {
        this.iv = AES256SecureUtil.key.substring(0, 16);

        byte[] keyBytes = new byte[16];
        byte[] b = AES256SecureUtil.key.getBytes("UTF-8");
        int len = b.length;
        if (len > keyBytes.length) {
            len = keyBytes.length;
        }
        System.arraycopy(b, 0, keyBytes, 0, len);
        SecretKeySpec keySpec = new SecretKeySpec(keyBytes, "AES");

        this.keySpec = keySpec;
    }


    /**
     * @author 김태경
     * @desc 문자열을 전달받아 암호화하여 암호화된 문자열을 리턴한다.
     * @param str
     * @return
     * @throws java.io.UnsupportedEncodingException
     * @throws NoSuchAlgorithmException
     * @throws NoSuchPaddingException
     * @throws InvalidKeyException
     * @throws InvalidAlgorithmParameterException
     * @throws IllegalBlockSizeException
     * @throws BadPaddingException
     */
    public String aesEncode(String str) throws java.io.UnsupportedEncodingException,
                                                    NoSuchAlgorithmException,
                                                    NoSuchPaddingException,
                                                    InvalidKeyException,
                                                    InvalidAlgorithmParameterException,
                                                    IllegalBlockSizeException,
                                                    BadPaddingException {
        Cipher c = Cipher.getInstance("AES/CBC/PKCS5Padding");
        c.init(Cipher.ENCRYPT_MODE, keySpec, new IvParameterSpec(iv.getBytes()));

        byte[] encrypted = c.doFinal(str.getBytes("UTF-8"));
        String enStr = new String(Base64.encodeBase64(encrypted));

        return enStr;
    }

    /**
     * @author 김태경
     * @desc 암호화된 문자열을 복호화 하여 리턴한다.
     * @param str
     * @return
     * @throws java.io.UnsupportedEncodingException
     * @throws NoSuchAlgorithmException
     * @throws NoSuchPaddingException
     * @throws InvalidKeyException
     * @throws InvalidAlgorithmParameterException
     * @throws IllegalBlockSizeException
     * @throws BadPaddingException
     */
    public String aesDecode(String str) throws java.io.UnsupportedEncodingException,
                                                        NoSuchAlgorithmException,
                                                        NoSuchPaddingException,
                                                        InvalidKeyException,
                                                        InvalidAlgorithmParameterException,
                                                        IllegalBlockSizeException,
                                                        BadPaddingException {
        Cipher c = Cipher.getInstance("AES/CBC/PKCS5Padding");
        c.init(Cipher.DECRYPT_MODE, keySpec, new IvParameterSpec(iv.getBytes("UTF-8")));

        byte[] byteStr = Base64.decodeBase64(str.getBytes());

        return new String(c.doFinal(byteStr),"UTF-8");
    }

}



