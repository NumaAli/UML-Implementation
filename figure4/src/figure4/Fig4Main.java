package figure4;

public class Fig4Main {
    public static void main(String[] args) {
        Order smallGround = new Order(50, 5, new Ground());
        Order bigGround = new Order(200, 20, new Ground());
        Order air = new Order(80, 3, new Air());

        System.out.printf("Small ground shipping cost: $%.2f, ETA: %s%n",
                smallGround.getShippingCost(), smallGround.getShippingDate());
        System.out.printf("Big ground shipping cost: $%.2f, ETA: %s%n",
                bigGround.getShippingCost(), bigGround.getShippingDate());
        System.out.printf("Air shipping cost: $%.2f, ETA: %s%n",
                air.getShippingCost(), air.getShippingDate());
    }
}
