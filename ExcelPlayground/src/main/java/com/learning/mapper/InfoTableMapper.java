package com.learning.mapper;

import org.json.JSONObject;
import org.json.JSONArray;

import java.util.List;
import java.util.Map;

public class InfoTableMapper {
    public JSONObject mapToJson(List<Map<String, Object>> rows){
        JSONObject result = new JSONObject();
        JSONArray dataArray = new JSONArray();

        for(Map<String, Object> row:rows){
            JSONObject jsonRow = new JSONObject();

            for (Map.Entry<String, Object> entry: row.entrySet()){
                jsonRow.put(entry.getKey(), entry.getValue() == null ? JSONObject.NULL : entry.getValue());
            }
            dataArray.put(jsonRow);
        }
        result.put("rows", dataArray);
        return result;
    }
}
