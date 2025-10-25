public class CancelledState implements IStateOrder {

    @Override
    public void pay(double payment) {
        System.out.println("You can't pay with order cancel");
    }

    @Override
    public void send() {
        System.out.println("You can't send with order cancel");
    }

    @Override
    public void deliver(String address) {
        System.out.println("You can't deliver with order cancel");
    }

    @Override
    public void cancel() {
        System.out.println("You can't cancel an order that is already cancelled");
    }
    
}
