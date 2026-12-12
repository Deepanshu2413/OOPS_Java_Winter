// Problem 7.2: Tight Coupling vs Loose Coupling
// Replace a hardcoded ConsoleLogger inside ReportJob with a Logger interface passed via constructor.

interface AppLogger { void log(String msg); }
class ReportJob {
    private final AppLogger logger;
    ReportJob(AppLogger logger) { this.logger = logger; } // loosely coupled
    void run() { logger.log("Report generated"); }
}
public class CouplingDemo {
    public static void main(String[] args) { new ReportJob(System.out::println).run(); }
}
