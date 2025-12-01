import java.util.HashMap;
import java.util.Map;

public class JobTemplateRegistry {
    private Map<String, JobPrototype> prototypes = new HashMap<>();
    public void TemplateRegister(String name, JobPrototype prototype) {
        prototypes.put(name, prototype);
    }
    public JobPrototype create(String name) {
        JobPrototype prototype =  prototypes.get(name);
        if (prototype == null) {
            throw new IllegalArgumentException("No prototype registered under name: " + name);
        }
        return prototype;
    }
}
