package com.learning.examples;

import com.learning.mapper.InfoTableMapper;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InfoTableMapperExample {

    public static void main(String[] args){
        List<Map<String, Object>> rows = new ArrayList<>();

        Map<String, Object> row1 = new LinkedHashMap<>();
        row1.put("Name", "John");
        row1.put("Age", 25);

        Map<String, Object> row2 = new LinkedHashMap<>();
        row2.put("Name", "Sara");
        row2.put("Age", 30);

        rows.add(row1);
        rows.add(row2);

        InfoTableMapper mapper = new InfoTableMapper();
        JSONObject result = mapper.mapToJson(rows);
        System.out.println(result.toString(2));
    }
}
