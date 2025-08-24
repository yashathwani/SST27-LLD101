public class ReportService {
    private Logger logger;

    ReportService(Logger logger)
    {
        this.logger = logger;
    }

    void generate() {
        logger.log("Generating daily report...");
        System.out.println("Report contents...");
    }
}