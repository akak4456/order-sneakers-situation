package example;

public class Customer {

    private long cash;
    private boolean likeDelivery;

    public Customer(long cash, boolean likeDelivery) {
        this.cash = cash;
        this.likeDelivery = likeDelivery;
    }

    public void askSneakers() {
        System.out.println("고객: Nike 운동화에 대해 알려주세요.");
    }

    public boolean canPay(long price) {
        return cash >= price;
    }

    public void pay(long price) {
        cash -= price;
        System.out.println("고객이 " + price + "원을 결제했습니다.");
    }

    public void refund(long price) {
        cash += price;
        System.out.println("고객이 " + price + "원을 환불 받았습니다.");
    }

    public boolean likeDelivery() {
        return likeDelivery;
    }

    public void wearSneakers(String feature) {
        System.out.println("고객: 신발을 신어보니 " + feature + "이 느껴져 기분이 좋아졌습니다.");
    }

    public void sayNextTime() {
        System.out.println("고객: 다음에 올게요.");
    }

    public long getCash() {
        return cash;
    }

    public void continueOrder() {
        System.out.println("고객: 주문 계속 진행하겠습니다.");
    }

    public void requestRefund() {
        System.out.println("고객: 환불 요청하겠습니다.");
    }
}
