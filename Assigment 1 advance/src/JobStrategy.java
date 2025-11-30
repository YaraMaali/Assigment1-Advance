public interface JobStrategy {
    void ExecuteStrategy(Job job, Connection connection);
}
