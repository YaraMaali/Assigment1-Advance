public class DataProcessingStrategy implements JobStrategy {
    @Override
    public void ExecuteStrategy(Job job, Connection connection) {
       connection.executeQuery("DataProcessing " + job.getName());
    }

}
