package com.hbsd._3dsy.common.utils;

import cn.hutool.core.date.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Date;

@Slf4j
@Component
public class ServiceLifeUtil {

    private final byte[] key = new byte[]{-26, 28, 42, -26, -71, 42, 45, -81, -81, -77, 32, -46, -93, -116, 98, 97};

    public boolean expired() {

//        AES aes = SecureUtil.aes(key);
////        byte[] encrypt = aes.encrypt(content);
////        byte[] decrypt = aes.decrypt(encrypt);
//        //加密为16进制表示
//        String encryptHex = aes.encryptHex(content);
////解密为原字符串
//        String decryptStr = aes.decryptStr(encryptHex);

        Date expiration = DateUtil.parse("2021/05/07");
        return expiration.getTime() - new Date().getTime()<=0;
    }
}
