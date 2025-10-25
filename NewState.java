public class NewState implements IStateOrder {

    private Order order;
    public boolean paid = false;

    NewState(Order order)
    {
        this.order = order;
    }

    @Override
    public void pay(double payment) 
    {
        System.out.println("Processing payment with value: " + payment);
        
        paid = true; 

        order.setState(new PaiedState());
    }

    @Override
    public void send() 
    {
        if (!this.paid)
        {
            System.out.println("You need to pay to send the order");
            return;
        }
        System.out.println("Sending the order");

        order.setState(new DeliveredState());
    }

    @Override
    public void deliver(String address) 
    {
        if (!this.paid)
        {
            System.out.println("You need to pay before deliver");
        }
        System.out.println("delivring the order in: " + address);
    }

    @Override
    public void cancel() 
    {
        System.out.println("Canceling your order");
        order.setState(new CancelledState());
    }
    
}