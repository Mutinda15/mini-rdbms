package com.example.mini_rdbms.db;

import java.util.*;

public class Repl {

    public static void start(Database db, Engine engine) {
        Scanner sc = new Scanner(System.in);
        System.out.println("MiniRDBMS ready. Type exit.");

        while (true) {
            System.out.print("db> ");
            String line = sc.nextLine();
            if (line.equalsIgnoreCase("exit")) break;

            try {
                String[] t = Parser.parse(line);

                switch (t[0].toUpperCase()) {
                    case "CREATE" -> {
                        LinkedHashMap<String, String> cols = new LinkedHashMap<>();
                        cols.put("id", "INT");
                        cols.put("name", "TEXT");
                        db.createTable(t[2], cols, "id", null);
                        System.out.println("OK");
                    }
                    case "INSERT" -> {
                        engine.insert(t[2],
                                List.of(Integer.parseInt(t[4]), t[5]));
                        System.out.println("OK");
                    }
                    case "SELECT" -> {
                        System.out.println(engine.selectAll(t[3]));
                    }
                    case "DELETE" -> {
                        engine.delete(t[2], t[4], Integer.parseInt(t[6]));
                        System.out.println("OK");
                    }
                    default -> System.out.println("Unknown command");
                }

            } catch (Exception e) {
                System.out.println("ERR: " + e.getMessage());
            }
        }
    }
}
