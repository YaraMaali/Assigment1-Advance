import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("===Task Maste Processing System (TMPS)===");
        ConnectionPool connPool = new ConnectionPool();//new connection

        JobTemplateRegistry templateRegistry = new JobTemplateRegistry();//create T
        templateRegistry.TemplateRegister("Weekly Email",new EmailJobTemplate("Email:","format=HTML;all=True","Email Template Body"));
        templateRegistry.TemplateRegister("Weekly DataProcessing",new DataProcessingJobTemplate("DataProcessing:","source=db1;target=db2","DataProcessing Template Body"));
        templateRegistry.TemplateRegister("Weekly Report",new ReportJobTemplate("Report:","format=PDF;brand=TaskMaster","Report Template Body"));
//to do task real +proxy(to protect)
        RealJobExecutor realExecutor = new RealJobExecutor(connPool);
        ProxyJobExecutor proxyExecutor = new ProxyJobExecutor(realExecutor);


        User canable = new User("canable", Arrays.asList("Email", "Report", "Data"));
          System.out.println("\n--- Create Email  Template ---");
          EmailJobTemplate emailTemplate = (EmailJobTemplate) templateRegistry.create("Weekly Email");
          Job emailJob = emailTemplate.cloneJob();
          emailJob.setRequestedBy(canable);
          System.out.println("\n--- Email Proxy ---");
          proxyExecutor.ExecuteStrategy(emailJob, canable);

        System.out.println("\n--- Create DataProcessing  Template ---");
       DataProcessingJobTemplate DataTemplate = (DataProcessingJobTemplate)templateRegistry.create("Weekly DataProcessing");
        Job DataJob = DataTemplate.cloneJob();
        DataJob.setRequestedBy(canable);
        System.out.println("\n---  Report Proxy ---");
        proxyExecutor.ExecuteStrategy(DataJob, canable);

        System.out.println("\n--- Create Report  Template ---");
        ReportJobTemplate reportTemplate = (ReportJobTemplate) templateRegistry.create("WeeklyReport");
        Job reportJob = reportTemplate.cloneJob();
        reportJob.setRequestedBy(canable);
        System.out.println("\n---  Report Proxy ---");
        proxyExecutor.ExecuteStrategy(reportJob, canable);

    }
        }

