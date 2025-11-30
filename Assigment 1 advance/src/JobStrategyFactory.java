import java.util.HashMap;
import java.util.Map;

public class JobStrategyFactory {
    private static final Map<String, JobStrategy> ALLstrategies = new HashMap<>();
    static {
        ALLstrategies.put("email", new EmailJobStrategy());
        ALLstrategies.put("data", new DataProcessingStrategy());
        ALLstrategies.put("report", new ReportGenerationStrategy());
    }
    public static JobStrategy getStrategy(String jobType) {
        JobStrategy strategyType=ALLstrategies.get(jobType);
        if (strategyType == null) {
            throw new IllegalArgumentException("Unknown Job Type: " + jobType);
        }
        return strategyType;
    }
    }


