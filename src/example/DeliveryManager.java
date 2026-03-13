package example;

public class DeliveryManager {

    private long sales;
    private int days;
    private int cost;

    public DeliveryManager(long sales, int days, int cost) {
        this.sales = sales;
        this.days = days;
        this.cost = cost;
    }

    public int getCost() {
        return cost;
    }

    public int getDays() {
        return days;
    }

    public void addSales(long money) {
        sales += money;
    }

    public void deliver(Customer customer, Sneaker sneaker) {
        System.out.println("배송 담당자: 택배 패키지를 만들어 고객에게 전달합니다.");
        customer.wearSneakers(sneaker.getFeature());
    }

    public void makePackage(Sneaker sneaker) {
        System.out.println("배송 담당자: 운동화를 포장합니다.");
    }

    public void deliver(Customer customer) {
        System.out.println("배송 담당자: 택배 패키지를 고객에게 전달합니다.");
    }
}
