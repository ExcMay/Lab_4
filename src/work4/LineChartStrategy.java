package work4;

public class LineChartStrategy implements ChartStrategy {
    public void displayChart(DataTable table) {
        System.out.println("Line chart: " + table.getData());
    }
}