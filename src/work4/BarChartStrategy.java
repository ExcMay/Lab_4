package work4;

/**
 * Стратегія відображення у вигляді стовпчастої діаграми
 */

public class BarChartStrategy implements ChartStrategy {
    public void displayChart(DataTable table) {
        System.out.println("Bar chart: " + table.getData());
    }
}