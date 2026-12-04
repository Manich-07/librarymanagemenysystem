public class Token {
    private int tokenNumber;
    private Customer customer;
    private String status;

    public Token(int tokenNumber, Customer customer) {
        this.tokenNumber = tokenNumber;
        this.customer = customer;
        this.status = "WAITING";
    }

    public int getTokenNumber() {
        return tokenNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayToken() {
        System.out.println(
                "Token: T" + String.format("%03d", tokenNumber)
                        + " | Customer: " + customer.getName()
                        + " | Status: " + status
        );
    }
}
