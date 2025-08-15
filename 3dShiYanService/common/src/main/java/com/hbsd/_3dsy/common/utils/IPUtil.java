package com.hbsd._3dsy.common.utils;

import javax.servlet.http.HttpServletRequest;

/**
 * 创建人：Created by 秦鹏.
 * 创建时间：2015/12/31.
 * 描述：获取IP工具类
 */
public class IPUtil {

    /**
     * 方法名：getIpAddr
     * 描 述：TODO（获取客户端IP）
     * 作 者：秦鹏
     * 时 间：2015/12/31 15:24
     * 返回类型：
     * 参 数：
     * 异 常：
     */
    public static String getIpAddr(HttpServletRequest request) {
        String ip = request.getHeader("x-forwarded-for");
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        if (ip.equals("0:0:0:0:0:0:0:1")) {
            ip = "本地";
        }
        if (ip.split(",").length > 1) {
            ip = ip.split(",")[0];
        }
        return ip;
    }

    /**
     * 方法名：getMACAddress
     * 描 述：TODO（获取客户端的mac地址）
     * 作 者：秦鹏
     * 时 间：2015/12/31 15:27
     * 返回类型：
     * 参 数：
     * 异 常：
     */
    /*public static String getMACAddress(String ip) {
        String str = "";
        String macAddress = "";
        try {
            Process p = Runtime.getRuntime().exec("nbtstat -A " + ip);
            InputStreamReader ir = new InputStreamReader(p.getInputStream());
            LineNumberReader input = new LineNumberReader(ir);
            for (int i = 1; i < 100; i++) {
                str = input.readLine();
                if (str != null) {
                    if (str.indexOf("MAC Address") > 1) {
                        macAddress = str.substring(str.indexOf("MAC Address") + 14, str.length());
                        break;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace(System.out);
        }
        return macAddress;
    }*/

    public static void main(String[] args) {
        IPUtil ipUtil = new IPUtil();
        //String mac = ipUtil.getMACAddress("192.168.0.119");
        //System.out.println(mac);
    }

}
