package pato.database;

import com.github.freva.asciitable.AsciiTable;

import pato.database.Models.Model;

import java.util.*;

public class PrintTable {

    public static void printTable(List<Map<String, Object>> rows) {
        if (rows == null || rows.isEmpty()) {
            System.out.println("Нет данных");
            return;
        }

        String[] headers = rows.get(0).keySet().toArray(new String[0]);

        Object[][] data = rows.stream()
                .map(row -> Arrays.stream(headers)
                        .map(row::get)
                        .toArray())
                .toArray(Object[][]::new);

        String table = AsciiTable.getTable(headers, data);
        System.out.println(table);
    }

    public static void printTableWithModels(Collection<? extends Model> models) {
        printTable(models.stream().map(model -> model.getMap()).toList());
    }
}
