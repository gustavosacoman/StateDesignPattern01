public class SentState implements IStateOrder{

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
        System.out.println("Delivering your order in address: " + address);

        order.setState(new SentState());
    }


    @Override
    public void cancel() 
    {
        System.out.println("Canceling your order");
        order.setState(new CancelledState());
    }
    
}
