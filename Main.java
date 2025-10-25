public class Main {
    public static void main(String[] args) {
        Order order = new Order();
        Order order2 = new Order();

        System.out.println("orde one");
        order.deliver("Rua teste teste do teste 1564");
        order.paid(50);
        order.send();
        order.deliver("Rua teste teste do teste 1564");
        order.deliver("Rua teste teste do teste 1564");
        order.cancel();

        System.out.println("Order two");
        order2.cancel();
    }


}
