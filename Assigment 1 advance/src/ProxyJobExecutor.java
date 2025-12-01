public class ProxyJobExecutor implements JobExecutorInterface{
    private final RealJobExecutor realExecutor;

    public ProxyJobExecutor(RealJobExecutor realExecutor){
        this.realExecutor = realExecutor;
    }
    @Override
    public void ExecuteStrategy(Job job, User user) {
        if (!User.hasPermission(job.getName())) {
            throw new SecurityException("User " + user.getName() + " is not allowed to execute job " + job.getName());
        }
        System.out.println("Job " + job.getName() + " started by " + user.getName());

        long startTime = System.currentTimeMillis();

        realExecutor.ExecuteStrategy(job, user);
        long endTime = System.currentTimeMillis();
        System.out.println("Job " + job.getName() + " finished in " + (endTime - startTime) + " ms");
    }
    }

