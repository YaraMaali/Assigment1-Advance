public class EmailJobStrategy implements JobStrategy{
    @Override
    public void ExecuteStrategy(Job job, Connection connection) {
connection.executeQuery("Sending email to: " + job.getName());
    }

}
