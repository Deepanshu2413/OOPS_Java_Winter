// Module 8 — Class Lab Q1: Application Configuration Manager
// CodeChef URL: https://www.codechef.com/practice/course/advanced-java/DPATTERN/problems/DPATTERNLAB2
// Copy-Paste Note: Copy ONLY the marked block into CodeChef's locked/named editor tab.

class Codechef {
    public static void main(String[] args) {
        ConfigurationManager c1 = ConfigurationManager.getInstance();
        ConfigurationManager c2 = ConfigurationManager.getInstance();
        c1.updateConfiguration("Production", "2.1");
        System.out.println(c2.getApplicationName() + " | " + c2.getEnvironment() + " | " + c2.getVersion() + " | same=" + (c1 == c2));
    }
}

// === COPY INTO CODECHEF (ConfigurationManager.java tab) - START ===
class ConfigurationManager {
    private static final ConfigurationManager INSTANCE = new ConfigurationManager();

    private String applicationName;
    private String environment;
    private String version;

    private ConfigurationManager() {
        applicationName = "EnterpriseApp";
        environment = "Development";
        version = "1.0";
    }

    public static ConfigurationManager getInstance() {
        return INSTANCE;
    }

    public String getApplicationName() { return applicationName; }
    public String getEnvironment() { return environment; }
    public String getVersion() { return version; }

    public void updateConfiguration(String environment, String version) {
        this.environment = environment;
        this.version = version;
    }
}
// === COPY INTO CODECHEF (ConfigurationManager.java tab) - END ===
