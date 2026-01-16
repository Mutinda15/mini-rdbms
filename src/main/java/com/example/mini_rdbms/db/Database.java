package com.example.mini_rdbms.db;

import java.util.*;

public class Database {
    private final Map<String, Table> tables = new HashMap<>();

    public void createTable(String name,
                            LinkedHashMap<String, String> columns,
                            String primaryKey,
                            List<String> uniqueKeys) {

        if (tables.containsKey(name))
            throw new RuntimeException("Table exists");

        tables.put(name, new Table(name, columns, primaryKey, uniqueKeys));
    }

    public Table table(String name) {
        Table t = tables.get(name);
        if (t == null) throw new RuntimeException("Table not found");
        return t;
    }
}
