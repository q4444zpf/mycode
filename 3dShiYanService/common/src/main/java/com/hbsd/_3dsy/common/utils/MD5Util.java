package com.hbsd._3dsy.common.utils;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MD5Util {

    private static final String encryModel = "MD5";

    /**
     * 32λmd5. 32位小写md5加密
     *
     * @param str
     * @return
     */
    public static String getMd5Str(String str) {
        return encrypt(str+"&xchzhsq2018");
        //return encrypt(encryModel, str+"&xchzhsq2018");
        //return encrypt(encryModel, str);
    }

    public static String encrypt(String algorithm, String str) {
        try {
            MessageDigest md = MessageDigest.getInstance(algorithm);
            md.update(str.getBytes());
            StringBuffer sb = new StringBuffer();
            byte[] bytes = md.digest();
            for (int i = 0; i < bytes.length; i++) {
                int b = bytes[i] & 0xFF;
                if (b < 0x10) {
                    sb.append('0');
                }
                sb.append(Integer.toHexString(b));
            }
            return sb.toString();
        } catch (Exception e) {
            return "";
        }
    }

    public static String encrypt(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(input.getBytes("utf-8"));
            byte b[] = md.digest();

            int i;

            StringBuffer buf = new StringBuffer("");
            for (int offset = 0; offset < b.length; offset++) {
                i = b[offset];
                if (i < 0) {
                    i += 256;
                }
                if (i < 16) {
                    buf.append("0");
                }
                buf.append(Integer.toHexString(i));
            }
            return buf.toString().toLowerCase();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();

        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String MD5Encode(String input, String characterEncoding) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            md.update(input.getBytes(characterEncoding));
            byte b[] = md.digest();

            int i;

            StringBuffer buf = new StringBuffer("");
            for (int offset = 0; offset < b.length; offset++) {
                i = b[offset];
                if (i < 0) {
                    i += 256;
                }
                if (i < 16) {
                    buf.append("0");
                }
                buf.append(Integer.toHexString(i));
            }
            return buf.toString().toUpperCase();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();

        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void main(String[] args){
        String aa = "APP_ZHSQ_ANDROIDapiCodeISysmgntService.operLoginappKeyAPP_ZHSQ_ANDROIDparams{\"username\":\"admin\",\"inputPassword\":\"\",\"password\":\"MTExMTEx\",\"kaptcha\":\"w2bb\"}timeStamp1526613475154tokenAPP_ZHSQ_ANDROID";
        String str = "APP_ZHSQ_ANDROIDapiCodeISysmgntService.sysLoginappKeyAPP_ZHSQ_ANDROIDparams{\"username\":\"admin\",\"inputPassword\":\"\",\"password\":\"MTExMTEx\",\"kaptcha\":\"w2bb\"}signtimeStamp1526613475154tokenAPP_ZHSQ_ANDROID";
        str += "&xchzhsq2018";
//        System.out.println(MD5Encode(str,"utf-8"));
//        System.out.println(MD5Encode(str,"GBK"));
//        System.out.println(MD5Encode(str,"iso8859-1"));
//        System.out.println(encrypt(encryModel,str));
    }
}
