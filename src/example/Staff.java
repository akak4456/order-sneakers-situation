package example;

public class Staff {

    private long sales;
    private Sneaker sneaker;
    private boolean inStock;

    public Staff(long sales, Sneaker sneaker, boolean inStock) {
        this.sales = sales;
        this.sneaker = sneaker;
        this.inStock = inStock;
    }

    public void explainSneakers() {
        System.out.println("직원: 이 Nike 운동화는 "
                + sneaker.getFeature()
                + "이 특징이며 가격은 "
                + sneaker.getPrice()
                + "원입니다.");
    }

    public boolean hasStock() {
        return inStock;
    }

    public Sneaker getSneaker() {
        return sneaker;
    }

    public void addSales(long money) {
        sales += money;
    }

    public void giveSneakers(Customer customer) {
        System.out.println("직원: 운동화를 고객에게 전달합니다.");
        customer.wearSneakers(sneaker.getFeature());
    }

    public void notifyNoStock() {
        System.out.println("직원: 죄송합니다. 현재 재고가 없습니다.");
    }

    public void askDelivery() {
        System.out.println("직원: 배송 주문을 하시겠습니까?");
    }

    public void sayHaveStock() {
        System.out.println("직원: Nike 운동화 재고가 있습니다.");
    }

    public void askPayment() {
        System.out.println("직원: 신발 가격 결제를 진행해주세요.");
    }

    public void requestDelivery(DeliveryManager manager, Sneaker sneaker) {
        System.out.println("직원: 배송 담당자에게 Nike 운동화 배송을 요청합니다.");
    }

    public void informDeliveryInfo(int days, int cost) {
        System.out.println("직원: 배송은 " + days + "일 소요되며 배송비는 " + cost + "원입니다.");
    }

    public void removeSales(long money) {
        sales -= money;
    }
}
