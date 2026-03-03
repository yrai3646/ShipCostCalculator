 public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        System.out.print("Enter your item price: $");
        double shippingcost;
        double price;


        price = input.nextDouble();

        if (price >= 100) {
            shippingcost = 0.0;                      // free shipping
        } else {
            shippingcost = price * 0.02;        // 2% shipping
        }

        double totalPrice = price + shippingcost;

        System.out.println("The shipping cost is: $" + shippingcost);
        System.out.printf("The total price is:    $%.2f%n", totalPrice);

    }

}
