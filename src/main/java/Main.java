public class Main {
    public static void main(String[] args) {

        Logger logger = Logger.getInstance();

        logger.write("Simulation started");
        logger.write("Processing data...");

        logger.setFileName("new_log.txt");
        logger.write("Logging to new file now");
        logger.write("Simulation finished");

        logger.close();
    }
}
