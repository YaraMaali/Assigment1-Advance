import java.util.HashMap;
import java.util.Map;

public class JobTemplateRegistry {
    private Map<String, JobPrototype> prototypesnew = new HashMap<>();
    public void TemplateRegister(String name, JobPrototype prototype) {
        prototypesnew.put(name, prototype);
    }
    public JobPrototype create(String name) {
        JobPrototype prototype =  prototypesnew.get(name);
        if (prototype == null) {
            throw new IllegalArgumentException("No prototype registered under name: " + name);
        }
        return (JobPrototype) prototype.cloneJob();
    }
}
