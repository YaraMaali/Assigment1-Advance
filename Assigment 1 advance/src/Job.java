public class Job {
    private String id;
    public static JobType type;//to violat string error during writing
    private String name;
    private String config;
    private User requestedBy;

    public Job(String id, JobType type, String name, String config) {
        this.id = id;
        this.type = type;
        this.name = name;
        this.config = config;
    }
    public String getId() { return id; }
    public static JobType getType() { return type; }
    public String getName() { return name; }
    public String getConfig() { return config; }
    public void setRequestedBy(User u) { this.requestedBy = u; }
    public User getRequestedBy() { return requestedBy;

}

    public enum JobType {
        Email,Data_Processing,Report;
}


}
