public class QueueReport {
    public void generateReport(QueueManager manager) {
        System.out.println("\n===== QUEUE REPORT =====");
        System.out.println("Total Tokens Generated: " + manager.getAllTokens().size());
        System.out.println("Customers Served: " + manager.getServedCount());
        System.out.println("Customers Waiting: " + manager.getWaitingCount());

        System.out.println("\n----- ALL TOKEN DETAILS -----");
        for (Token token : manager.getAllTokens()) {
            token.displayToken();
        }
    }
}
