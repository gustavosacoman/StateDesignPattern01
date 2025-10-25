public class PaiedState implements IStateOrder{


    private Order order;
    
    @Override
    public void pay(double payment) {
        System.out.println("your payment is already made");
    }

    @Override
    public void send() {
        System.out.println("Your order is being sending");

        order.setState(new DeliveredState());
    }

    @Override
    public void deliver(String address) {
        System.out.println("you can't deliver before send");
    }

  
    @Override
    public void cancel() 
    {
        System.out.println("Canceling your order");
        order.setState(new CancelledState());
    }
    
}
