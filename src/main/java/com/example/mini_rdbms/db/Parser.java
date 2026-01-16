package com.example.mini_rdbms.db;

public class Parser {
    public static String[] parse(String sql) {
        return sql.trim().replace(";", "").split("\\s+");
    }
}
