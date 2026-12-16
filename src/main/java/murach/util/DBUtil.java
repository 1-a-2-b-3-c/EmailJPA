package murach.util;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;


public class DBUtil {
    private static final EntityManagerFactory emf = createEntityManagerFactory();

    private static EntityManagerFactory createEntityManagerFactory() {
        Map<String, Object> properties = new HashMap<>();
        properties.put("jakarta.persistence.jdbc.url", requiredEnvironmentVariable("DB_URL"));
        properties.put("jakarta.persistence.jdbc.user", requiredEnvironmentVariable("DB_USER"));
        properties.put("jakarta.persistence.jdbc.password", requiredEnvironmentVariable("DB_PASSWORD"));
        return Persistence.createEntityManagerFactory("emailListPU", properties);
    }

    private static String requiredEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Required environment variable is not set: " + name);
        }
        return value;
    }

    public static EntityManagerFactory getEmFactory() {
        return emf;
    }
}
