import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;

public class QueueManager {
    private Queue<Token> waitingQueue = new LinkedList<>();
    private ArrayList<Token> allTokens = new ArrayList<>();

    private int nextTokenNumber = 1;
    private Token currentToken;
    private int servedCount;

    public void generateToken(String name, String phone) {
        Customer customer = new Customer(name, phone);
        Token token = new Token(nextTokenNumber++, customer);

        waitingQueue.add(token);
        allTokens.add(token);

        System.out.println("Token generated successfully!");
        token.displayToken();
    }

    public void callNextCustomer() {
        if (waitingQueue.isEmpty()) {
            System.out.println("No customers waiting.");
            return;
        }

        currentToken = waitingQueue.poll();
        currentToken.setStatus("SERVED");
        servedCount++;

        System.out.println("\nNow Serving:");
        currentToken.displayToken();
    }

    public void displayWaitingQueue() {
        if (waitingQueue.isEmpty()) {
            System.out.println("Waiting queue is empty.");
            return;
        }

        System.out.println("\n----- WAITING QUEUE -----");
        for (Token token : waitingQueue) {
            token.displayToken();
        }
    }

    public void cancelToken(int tokenNumber) {
        Iterator<Token> iterator = waitingQueue.iterator();
        while (iterator.hasNext()) {
            Token token = iterator.next();
            if (token.getTokenNumber() == tokenNumber) {
                iterator.remove();
                token.setStatus("CANCELLED");
                System.out.println("Token cancelled successfully.");
                return;
            }
        }

        System.out.println("Waiting token not found.");
    }

    public Token getCurrentToken() {
        return currentToken;
    }

    public ArrayList<Token> getAllTokens() {
        return allTokens;
    }

    public int getServedCount() {
        return servedCount;
    }

    public int getWaitingCount() {
        return waitingQueue.size();
    }
}
