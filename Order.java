public class Order {
    
    private IStateOrder state;
    public Order()
    {
        this.state = new NewState(this);
    }
    public void setState(IStateOrder state) {
        this.state = state;
    }
    
    public void paid(double payment)
    {
        state.pay(payment);
    }

    public void send()
    {
        state.send();
    }

    public void deliver(String address)
    {
        state.deliver(address);
    }

    public void cancel()
    {
        state.cancel();
    }
}