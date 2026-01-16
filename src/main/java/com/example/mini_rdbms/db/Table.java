package com.example.mini_rdbms.db;

import java.util.*;

public class Table {
    public final String name;
    public final LinkedHashMap<String, String> columns;
    public final List<Map<String, Object>> rows = new ArrayList<>();
    public final Map<String, HashIndex> indexes = new HashMap<>();

    public Table(String name,
                 LinkedHashMap<String, String> columns,
                 String primaryKey,
                 List<String> uniqueKeys) {

        this.name = name;
        this.columns = columns;

        if (primaryKey != null) {
            indexes.put(primaryKey, new HashIndex());
        }
        if (uniqueKeys != null) {
            for (String u : uniqueKeys) {
                indexes.put(u, new HashIndex());
            }
        }
    }
}
