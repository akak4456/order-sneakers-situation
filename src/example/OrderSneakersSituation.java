package example;

public class OrderSneakersSituation {

    public static void main(String[] args){

        boolean isCustomerLikeDelivery = true; // 고객의 배송 주문 선호 여부

        String nikeSneakersFeature = "편안함"; // 안정감 | 편안함 | 가벼움 등 신발 특징
        long nikeSneakersPrice = 90_000;
        boolean havingNikeSneakersInStore = false; // 매장 Nike sneakers 재고 여부

        int daysForDeliver = 3;
        int costForDeliver = 15_000;

        Customer customer = new Customer(100000, isCustomerLikeDelivery);
        Sneaker sneaker = new Sneaker(nikeSneakersFeature, nikeSneakersPrice);
        Staff staff = new Staff(100000, sneaker, havingNikeSneakersInStore);
        DeliveryManager deliveryManager = new DeliveryManager(100000, daysForDeliver, costForDeliver);

        customer.askSneakers();
        staff.explainSneakers();

        if (!customer.canPay(sneaker.getPrice())) {
            customer.sayNextTime();
            return;
        }

        if (staff.hasStock()) {
            staff.sayHaveStock();
            customer.continueOrder();
            staff.askPayment();
            customer.pay(sneaker.getPrice());
            staff.addSales(sneaker.getPrice());
            staff.giveSneakers(customer);
        } else {

            staff.notifyNoStock();
            staff.askDelivery();

            if (!customer.likeDelivery()) {
                customer.sayNextTime();
                return;
            }

            customer.continueOrder();
            staff.askPayment();
            customer.pay(sneaker.getPrice());
            staff.addSales(sneaker.getPrice());
            staff.requestDelivery(deliveryManager, sneaker);

            int deliveryDays = deliveryManager.getDays();
            int deliveryCost = deliveryManager.getCost();

            staff.informDeliveryInfo(deliveryDays, deliveryCost);

            if (customer.getCash() < deliveryCost) {

                System.out.println("고객: 배송비까지는 부담이 어렵네요.");
                customer.requestRefund();
                staff.removeSales(sneaker.getPrice());
                customer.refund(sneaker.getPrice());
                customer.sayNextTime();
            } else {
                customer.continueOrder();
                deliveryManager.makePackage(sneaker);
                deliveryManager.deliver(customer);
                customer.pay(deliveryCost);
                deliveryManager.addSales(deliveryCost);
                customer.wearSneakers(sneaker.getFeature());
            }
        }
    }
}