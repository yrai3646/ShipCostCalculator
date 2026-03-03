import java.util.Scanner;

public class Main {
    public class ShipCostCalculator {

        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);
            double shippingcost;


            System.out.print("Enter your item price: $");
            double price = Double.parseDouble(scanner.nextLine());
            System.out.println(price);

            if (price >= 100) {
                shippingcost = 0.0;

            }
            else
            {
                shippingcost = price * 0.02;

            }
            double totalPrice = price + shippingcost;

            System.out.println("The shipping cost is: $"+ shippingcost);
            System.out.printf("The total price is:    $%.2f%n", totalPrice);

        }
    }