import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== TMPS Naive Starter App ===");
        ConnectionPool connPool = new ConnectionPool();
        JobTemplateRegistry templateRegistry = new JobTemplateRegistry();

        templateRegistry.TemplateRegister("MonthlyReport",
                new ReportJobTemplate("MonthlyReport", "format=PDF;brand=TaskMaster", "Report Body"));

        templateRegistry.TemplateRegister("MonthlyEmail",
                new EmailJobTemplate("MonthlyEmail", "format=PDF;all=true", "Email Body"));

        templateRegistry.TemplateRegister("DataProcessingJob",
                new DataProcessingJobTemplate("DataJob", "dataset=Q4", "Data Template Body"));

        // إنشاء RealExecutor و ProxyExecutor
        RealJobExecutor realExecutor = new RealJobExecutor(connPool);
        ProxyJobExecutor proxyExecutor = new ProxyJobExecutor(realExecutor);

        // المستخدم مع صلاحيات
        User alice = new User("Alice", Arrays.asList("Email", "Report"));

        System.out.println("\n--- Create Report Job from Prototype ---");

        // استنساخ Job من Registry بدلاً من البناء من الصفر
        Job reportJob = templateRegistry.create("MonthlyReport").cloneJob();
        reportJob.setRequestedBy(alice);

        System.out.println("\n--- Execute job via Proxy ---");
        proxyExecutor.ExecuteStrategy(reportJob, alice);

        System.out.println("\n--- Create Email Job from Prototype ---");
        Job emailJob = templateRegistry.create("MonthlyEmail").cloneJob();
        emailJob.setRequestedBy(alice);

        System.out.println("\n--- Execute job via Proxy ---");
        proxyExecutor.ExecuteStrategy(emailJob, alice);
    }
    }
}