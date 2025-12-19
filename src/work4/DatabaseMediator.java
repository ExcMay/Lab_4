package work4;

import java.util.*;

/**
 * Посередник між таблицями
 * Перевіряє дотримання обмежень зовнішніх ключів
 * Реалізує шаблон Mediator
 */

public class DatabaseMediator {
    private List<ForeignKeyConstraint> constraints = new ArrayList<>();

    public void addConstraint(ForeignKeyConstraint c) {
        constraints.add(c);
    }

    public boolean validate(Table table, Map<String, Object> row) {
        for (ForeignKeyConstraint c : constraints) {
            if (c.child == table) {
                boolean found = false;
                for (Map<String, Object> parentRow : c.parent.getRows()) {
                    if (parentRow.get(c.parentField)
                            .equals(row.get(c.childField))) {
                        found = true;
                    }
                }
                return found;
            }
        }
        return true; // no constraint
    }
}