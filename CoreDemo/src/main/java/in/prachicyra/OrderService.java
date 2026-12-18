package in.prachicyra;

public class OrderService {

    EmailService not = new EmailService();
    public void placeOrder()
    {
        System.out.println("Order placed");
        not.sendNotification();
    }
}
