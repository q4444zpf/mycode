package com.hbsd._3dsy.common.utils;

import java.util.Calendar;
import java.util.Date;

/**
 * Created by Administrator on 2018/5/10.
 */
public class GetAge {
    public static Integer getAge(Date birthDay) {
        Calendar cal = Calendar.getInstance();

        if (cal.before(birthDay)) {
            throw new IllegalArgumentException(
                    "The birthDay is before Now.It's unbelievable!");
        }
        Integer yearNow = cal.get(Calendar.YEAR);
        Integer monthNow = cal.get(Calendar.MONTH);
        Integer dayOfMonthNow = cal.get(Calendar.DAY_OF_MONTH);
        cal.setTime(birthDay);

        Integer yearBirth = cal.get(Calendar.YEAR);
        Integer monthBirth = cal.get(Calendar.MONTH);
        Integer dayOfMonthBirth = cal.get(Calendar.DAY_OF_MONTH);

        Integer age = yearNow - yearBirth;

        if (monthNow <= monthBirth) {
            if (monthNow == monthBirth) {
                if (dayOfMonthNow < dayOfMonthBirth) age--;
            }else{
                age--;
            }
        }
        return age;
    }
}
