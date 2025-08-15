package com.hbsd._3dsy.common.utils;

import java.util.ArrayList;
import java.util.List;

public class StringJoin {
    public List<String> stringJoin(String ids) {
        List<String> id_list = new ArrayList<>();
        String[] file_ids = ids.split(",");
        for (int i = 0; i < file_ids.length; i++) {
            id_list.add(file_ids[i]);
        }
        return id_list;
    }
}
