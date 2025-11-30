public class RealJobExecutor implements JobExecutorInterface{
    private final ConnectionPool connectionPool;
    public RealJobExecutor(ConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }
    @Override
    public void ExecuteStrategy(Job job, User user) {
        JobStrategy strategy = JobStrategyFactory.getStrategy(job.getType().name());
        Connection connection = connectionPool.acquire();
        try {
            strategy.ExecuteStrategy(job, connection);
        } finally {
            ConnectionPool.release(connection);
        }
    }

}
