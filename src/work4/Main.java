package work4;

import java.util.*;

/**
 * Демонстрація роботи шаблонів Mediator та Strategy
 */

public class Main {
    public static void main(String[] args) {

        // До завдання 1(варіант 6)
        DatabaseMediator mediator = new DatabaseMediator();

        Table departments = new Table("Departments", mediator);
        Table employees = new Table("Employees", mediator);

        mediator.addConstraint(new ForeignKeyConstraint(
                employees, "dep_id",
                departments, "id"
        ));

        Map<String, Object> dep = new HashMap<>();
        dep.put("id", 1);
        dep.put("name", "IT");
        departments.add(dep);

        Map<String, Object> emp1 = new HashMap<>();
        emp1.put("name", "Anton");
        emp1.put("dep_id", 1);
        employees.add(emp1);

        Map<String, Object> emp2 = new HashMap<>();
        emp2.put("name", "Ivan");
        emp2.put("dep_id", 99);
        employees.add(emp2);


        // До завдання 2(варіант 1)
        DataTable table = new DataTable("Sales");
        table.addData("Jan", 100.0);
        table.addData("Feb", 150.0);

        table.setChartStrategy(new BarChartStrategy());
        table.display();

        table.setChartStrategy(new PieChartStrategy());
        table.display();
    }
}