public class EmailJobTemplate implements JobPrototype{
    private final String name;
    private final String config;
    private final String templateBody;

    public  EmailJobTemplate( String name, String config, String templateBody) {
        this.name = name;
        this.config = config;
        this.templateBody = templateBody;
    }

    public String getConfig() {
        return config;
    }

    public String getTemplateBody() {
        return templateBody;
    }

    @Override
    public Job cloneJob() {
        String id = "Email=>"+ System.currentTimeMillis();
        return new Job(id, Job.JobType.Email, name, config);}
           
    

    @Override
    public String GetJobType() {
        return "Email";
    }

}
