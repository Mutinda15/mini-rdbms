package com.example.mini_rdbms.db;

import java.util.HashMap;
import java.util.Map;

public class HashIndex {
    private final Map<Object, Integer> map = new HashMap<>();

    public void put(Object key, int rowId) {
        if (map.containsKey(key)) {
            throw new RuntimeException("Duplicate key: " + key);
        }
        map.put(key, rowId);
    }

    public Integer get(Object key) {
        return map.get(key);
    }

    public void remove(Object key) {
        map.remove(key);
    }
}
