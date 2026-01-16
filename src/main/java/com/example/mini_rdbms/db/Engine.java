package com.example.mini_rdbms.db;

import java.util.*;

public class Engine {
    private final Database db;

    public Engine(Database db) {
        this.db = db;
    }

    public void insert(String tableName, List<Object> values) {
        Table t = db.table(tableName);

        Map<String, Object> row = new LinkedHashMap<>();
        int i = 0;
        for (String col : t.columns.keySet()) {
            row.put(col, values.get(i++));
        }

        int rowId = t.rows.size();

        for (var e : t.indexes.entrySet()) {
            e.getValue().put(row.get(e.getKey()), rowId);
        }

        t.rows.add(row);
    }

    public List<Map<String, Object>> selectAll(String table) {
        return db.table(table).rows;
    }

    public void delete(String table, String col, Object value) {
        Table t = db.table(table);
        HashIndex idx = t.indexes.get(col);

        if (idx == null) throw new RuntimeException("No index");

        Integer rowId = idx.get(value);
        if (rowId != null) {
            t.rows.set(rowId, null);
            idx.remove(value);
        }
    }

    public List<Map<String, Object>> join(
            String t1, String t2, String c1, String c2) {

        Table A = db.table(t1);
        Table B = db.table(t2);

        List<Map<String, Object>> out = new ArrayList<>();

        for (var r1 : A.rows) {
            if (r1 == null) continue;
            for (var r2 : B.rows) {
                if (r2 == null) continue;
                if (r1.get(c1).equals(r2.get(c2))) {
                    Map<String, Object> m = new HashMap<>();
                    m.putAll(r1);
                    m.putAll(r2);
                    out.add(m);
                }
            }
        }
        return out;
    }
}
