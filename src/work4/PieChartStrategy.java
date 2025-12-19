package work4;

public class PieChartStrategy implements ChartStrategy {
    public void displayChart(DataTable table) {
        System.out.println("Pie chart: " + table.getData());
    }
}