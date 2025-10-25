public interface IStateOrder {

    void pay(double payment);

    void send();

    void deliver(String address);

    void cancel();

}