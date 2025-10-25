public class DeliveredState implements IStateOrder {

    private Order order;
    
    @Override
    public void pay(double payment) {
        System.out.println("your payment is already made");
    }

    @Override
    public void send() {
        System.out.println("your order is already sent");
    }

    @Override
    public void deliver(String address) {
        System.out.println("your order is already delivered");
    }

    @Override
    public void cancel() 
    {
        System.out.println("Your order is already delivered you can't cancel");
    }
    
}
