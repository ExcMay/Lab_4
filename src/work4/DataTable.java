package work4;

import java.util.*;

/**
 * Таблиця з числовими даними, яка використовує стратегію
 * для відображення у вигляді діаграми
 */

public class DataTable {
    private String name;
    private Map<String, Double> data = new HashMap<>();
    private ChartStrategy strategy;

    public DataTable(String name) {
        this.name = name;
    }

    public Map<String, Double> getData() {
        return data;
    }

    public void addData(String key, Double value) {
        data.put(key, value);
    }

    public void setChartStrategy(ChartStrategy strategy) {
        this.strategy = strategy;
    }

    public void display() {
        System.out.println("Display table: " + name);
        if (strategy != null)
            strategy.displayChart(this);
    }
}