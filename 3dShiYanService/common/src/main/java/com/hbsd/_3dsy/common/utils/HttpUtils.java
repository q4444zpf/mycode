package com.hbsd._3dsy.common.utils;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpStatus;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.ssl.SSLContextBuilder;
import org.apache.http.ssl.TrustStrategy;
import org.apache.http.util.EntityUtils;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

/**
 * Created by Administrator on 2019/4/11.
 */
public class HttpUtils {
    /**
     * 创建没有证书的SSL链接工厂类
     *
     * @return
     * @throws NoSuchAlgorithmException
     * @throws KeyStoreException
     * @throws KeyManagementException
     */
    public static SSLConnectionSocketFactory getSSLConnectionSocketFactory() throws NoSuchAlgorithmException,
            KeyStoreException, KeyManagementException {
        SSLContextBuilder context = new SSLContextBuilder().useProtocol("TLSv1.2");

        context.loadTrustMaterial(null, new TrustStrategy() {

            public boolean isTrusted(X509Certificate[] arg0, String arg1)
                    throws CertificateException {
                // TODO Auto-generated method stub
                return false;
            }
            // @Override
//			public boolean isTrusted(X509Certificate[] arg0, String arg1)
//					throws CertificateException {
//				return true;
//			}
        });
        return new SSLConnectionSocketFactory(context.build());
    }

    /**
     * 链接GET请求
     *
     * @param url
     * @return
     * @throws KeyManagementException
     * @throws NoSuchAlgorithmException
     * @throws KeyStoreException
     * @throws ClientProtocolException
     * @throws IOException
     */
    public static String connectGetUrl(String url, String cookie) throws KeyManagementException,
            NoSuchAlgorithmException, KeyStoreException, ClientProtocolException, IOException {
        SSLConnectionSocketFactory sslsf = getSSLConnectionSocketFactory();
        CloseableHttpClient client = HttpClients.custom().setSSLSocketFactory(sslsf).build();
        RequestConfig config = RequestConfig.custom().setSocketTimeout(10000).setConnectTimeout(5000).build();
        HttpGet httpGet = null;
        CloseableHttpResponse resp = null;
        String jsonString = "";
        try {
            httpGet = new HttpGet(url);
            httpGet.setConfig(config);
            httpGet.setHeader("Cookie", cookie);
            resp = client.execute(httpGet);

            HttpEntity entity = resp.getEntity();
            jsonString = EntityUtils.toString(entity, "UTF-8");
        } finally {
            if (resp != null) {
                try {
                    resp.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (httpGet != null) {
                httpGet.releaseConnection();
            }
        }
        return jsonString;
    }

    /**
     * 链接POST请求
     *
     * @param url
     * @param jsonParm
     * @return
     * @throws KeyManagementException
     * @throws NoSuchAlgorithmException
     * @throws KeyStoreException
     * @throws ClientProtocolException
     * @throws IOException
     */
    public static String[] connectPostUrl(String url, String jsonParm, String cookies) throws KeyManagementException,
            NoSuchAlgorithmException, KeyStoreException, ClientProtocolException, IOException {
        SSLConnectionSocketFactory sslsf = getSSLConnectionSocketFactory();
        CloseableHttpClient client = HttpClients.custom().setSSLSocketFactory(sslsf).build();
        RequestConfig config = RequestConfig.custom().setSocketTimeout(10000).setConnectTimeout(5000).build();
        HttpPost httpPost = null;
        CloseableHttpResponse resp = null;
        try {
            httpPost = new HttpPost(url);
            httpPost.setConfig(config);
            StringEntity params = new StringEntity(jsonParm, "UTF-8");
            params.setContentType("application/json");
            httpPost.setEntity(params);

            //如果有cookies
            if (cookies != "") {
                httpPost.setHeader("Cookie", cookies);
            }
            resp = client.execute(httpPost);

            // 获取返回
            HttpEntity entity = resp.getEntity();
            String jsonString = EntityUtils.toString(entity, "UTF-8");

            // 获取头部
            Header[] hs = resp.getHeaders("Set-Cookie");
            String headCookie = hs[0].toString();

            if (resp.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                String[] strArray = {headCookie, jsonString};
                return strArray;
            }
        } catch (IOException e) {
            if (e instanceof org.apache.http.conn.ConnectTimeoutException) {
                throw new org.apache.http.conn.ConnectTimeoutException("connect timed out");
            }
            if (e instanceof java.net.SocketTimeoutException) {
                throw new java.net.SocketTimeoutException("Read timed out");
            }
//			System.out.println(e);
            throw new IOException("IOException");
        } finally {
            if (resp != null) {
                try {
                    resp.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (httpPost != null) {
                httpPost.releaseConnection();
            }
            try {
                client.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
    /**
     * 下载文件到指定目录
     * @param dowUrl:http地址
     * @param  dowPath:指定目录
     * */
    public static String download(String dowUrl, String dowPath){
        try {

            URL url = new URL(dowUrl);

            URLConnection urlConnection = url.openConnection();

            HttpURLConnection httpURLConnection = (HttpURLConnection) urlConnection;// http的连接类

            //String contentType = httpURLConnection.getContentType();//请求类型,可用来过滤请求，

            httpURLConnection.setConnectTimeout(1000*5);//设置超时

            httpURLConnection.setRequestMethod("POST");//设置请求方式，默认是GET

            httpURLConnection.setRequestProperty("Charset", "UTF-8");// 设置字符编码

            httpURLConnection.connect();// 打开连接

            BufferedInputStream bin = new BufferedInputStream(httpURLConnection.getInputStream());

            String path = dowPath;// 指定存放位置
            File filed = new File(path);

            OutputStream out = new FileOutputStream(filed);
            int size = 0;

            byte[] b = new byte[2048];
            //把输入流的文件读取到字节数据b中，然后输出到指定目录的文件
            while ((size = bin.read(b)) != -1) {
                out.write(b, 0, size);
            }
            // 关闭资源
            bin.close();
            out.close();
            return "200";
        } catch (MalformedURLException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return "500";
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return "400";
        }
    }
}
