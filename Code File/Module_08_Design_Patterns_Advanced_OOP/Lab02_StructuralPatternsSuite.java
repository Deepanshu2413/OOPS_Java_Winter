import java.util.ArrayList;
import java.util.List;

public class Lab02_StructuralPatternsSuite {

    // 1. Adapter
    interface MediaPlayer {
        void play(String filename);
    }

    static class LegacyWavPlayer {
        void playWavFile(String path) {
            System.out.println("[LegacyWavPlayer] Playing WAV stream: " + path);
        }
    }

    static class WavPlayerAdapter implements MediaPlayer {
        private final LegacyWavPlayer legacy = new LegacyWavPlayer();

        @Override
        public void play(String filename) {
            legacy.playWavFile(filename);
        }
    }

    // 2. Decorator
    interface Beverage {
        double cost();
        String description();
    }

    static class Espresso implements Beverage {
        @Override public double cost() { return 80.0; }
        @Override public String description() { return "Espresso"; }
    }

    abstract static class BeverageDecorator implements Beverage {
        protected final Beverage base;
        BeverageDecorator(Beverage base) { this.base = base; }
    }

    static class SteamedMilk extends BeverageDecorator {
        SteamedMilk(Beverage base) { super(base); }
        @Override public double cost() { return base.cost() + 20.0; }
        @Override public String description() { return base.description() + " + Steamed Milk"; }
    }

    static class CaramelSyrup extends BeverageDecorator {
        CaramelSyrup(Beverage base) { super(base); }
        @Override public double cost() { return base.cost() + 15.0; }
        @Override public String description() { return base.description() + " + Caramel"; }
    }

    // 3. Proxy (lazy loading + access control)
    interface Report {
        void render(String userRole);
    }

    static class HeavyReport implements Report {
        HeavyReport(String name) {
            System.out.println("  [HeavyReport] Loading large dataset for " + name + "...");
        }
        @Override public void render(String userRole) {
            System.out.println("  [HeavyReport] Rendering confidential financial report.");
        }
    }

    static class ReportProxy implements Report {
        private final String reportName;
        private HeavyReport realReport;

        ReportProxy(String reportName) { this.reportName = reportName; }

        @Override
        public void render(String userRole) {
            if (!"ADMIN".equalsIgnoreCase(userRole)) {
                System.out.println("[ReportProxy] Access DENIED for role: " + userRole);
                return;
            }
            if (realReport == null) {
                realReport = new HeavyReport(reportName); // lazy init
            }
            realReport.render(userRole);
        }
    }

    // 4. Facade
    static class BuildSystem { void compile() { System.out.println("  1. Compiled sources"); } }
    static class TestRunner { void runTests() { System.out.println("  2. Passed all tests"); } }
    static class ArtifactUploader { void upload(String svc) { System.out.println("  3. Uploaded " + svc); } }

    static class DeploymentFacade {
        private final BuildSystem build = new BuildSystem();
        private final TestRunner tests = new TestRunner();
        private final ArtifactUploader uploader = new ArtifactUploader();

        void deploy(String service) {
            System.out.println("[Facade] Deploying " + service + ":");
            build.compile();
            tests.runTests();
            uploader.upload(service);
        }
    }

    // 5. Composite
    interface StorageNode {
        int sizeKb();
    }

    static class FileLeaf implements StorageNode {
        private final int kb;
        FileLeaf(int kb) { this.kb = kb; }
        @Override public int sizeKb() { return kb; }
    }

    static class DirectoryComposite implements StorageNode {
        private final List<StorageNode> children = new ArrayList<>();
        void add(StorageNode node) { children.add(node); }
        @Override public int sizeKb() {
            return children.stream().mapToInt(StorageNode::sizeKb).sum();
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Adapter ===");
        MediaPlayer player = new WavPlayerAdapter();
        player.play("intro_theme.wav");

        System.out.println("\n=== 2. Decorator ===");
        Beverage order = new CaramelSyrup(new SteamedMilk(new Espresso()));
        System.out.println(order.description() + " = INR " + order.cost());

        System.out.println("\n=== 3. Proxy ===");
        Report proxy = new ReportProxy("Q4_BalanceSheet");
        proxy.render("GUEST");
        proxy.render("ADMIN");
        proxy.render("ADMIN"); // already loaded, skips re-init

        System.out.println("\n=== 4. Facade ===");
        new DeploymentFacade().deploy("billing-service");

        System.out.println("\n=== 5. Composite ===");
        DirectoryComposite root = new DirectoryComposite();
        DirectoryComposite docs = new DirectoryComposite();
        docs.add(new FileLeaf(120));
        docs.add(new FileLeaf(80));
        root.add(docs);
        root.add(new FileLeaf(300));
        System.out.println("Total recursive storage size: " + root.sizeKb() + " KB");
    }
}

