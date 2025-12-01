import java.util.*;

public class User {
    private final String name;
    private static  List<String> permissions=null; // naive permission labels

    public User(String name, List<String> permissions) {
        this.name = name;
        this.permissions = permissions == null ? new ArrayList<>() : permissions;
    }

    public String getName() { return name; }
    public static boolean hasPermission(String perm) {
        return permissions.contains(perm);
    }
}
