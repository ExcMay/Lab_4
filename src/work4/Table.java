package work4;

import java.util.*;

/**
 * Представляє реляційну таблицю.
 * Зберігає записи та передає перевірку зовнішніх ключів об'єкту-посереднику (DatabaseMediator).
 * Реалізація шаблону: Mediator.
 */

public class Table {
    private String name;
    private List<Map<String, Object>> rows = new ArrayList<>();
    private DatabaseMediator mediator;

    public Table(String name, DatabaseMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    public List<Map<String, Object>> getRows() {
        return rows;
    }

    /**
     * Додає новий запис до таблиці через перевірку посередником.
     * @param row новий рядок таблиці у вигляді Map
     */

    public void add(Map<String, Object> row) {
        System.out.println("Table.add() in " + name + ": " + row);
        if (mediator.validate(this, row)) {
            rows.add(row);
            System.out.println("Added to " + name);
        } else {
            System.out.println("Foreign key error in " + name);
        }
    }
}