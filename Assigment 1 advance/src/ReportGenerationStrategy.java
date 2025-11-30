public class ReportGenerationStrategy implements JobStrategy {
    @Override
    public void ExecuteStrategy(Job job, Connection connection) {
        connection.executeQuery("Report " + job.getName());

    }
}