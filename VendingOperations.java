import java.util.*;

public class VendingOperations extends VendingMachine implements VendingMachineOperations {
    private Hashtable<Integer, Double> prices;
    private Scanner scanner = new Scanner(System.in);
    private double totalPrice;
    private double change;
    private boolean discountApplied = false;
    private boolean paymentProcessed = false;

    //constructor
    public VendingOperations() {
        super(); 
        prices(); 
        processPayment();
    }

    //Overloaded constructor
    public VendingOperations(int value) {
        super(value);
        prices();
        processPayment();
    }

    //Interface Implimentation - method that saves all the prices.
    @Override
    public void prices() {
        prices = new Hashtable<>();
        prices.put(1, 9.90);
        prices.put(2, 5.49);
        prices.put(3, 2.64);
        prices.put(4, 3.99);
        prices.put(5, 10.24);
    }

    // Interface Implimentation - method that processes payment.
    @Override
    public void processPayment() {
        if (paymentProcessed) return; 
        paymentProcessed = true;

        double price1 = getItemPrice(getOption1());
        double price2 = getItemPrice(getOption2());

        totalPrice = price1 + price2;

        if (getOption1() != null && getOption1().equals(getOption2())) {
            discountApplied = true;
            totalPrice = price1;
        }

        System.out.print("You are paying: ");
        double userMoney = scanner.nextDouble();
        change = userMoney - totalPrice;
    }

    //Getter
    private double getItemPrice(String item) {
        if (item == null) return 0.0;
        for (Map.Entry<Integer, String> entry : getItemMap().entrySet()) {
            if (entry.getValue().equals(item)) {
                return prices.getOrDefault(entry.getKey(), 0.0);
            }
        }
        return 0.0;
    }

    // overriding equals method
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof VendingOperations) {
            VendingOperations other = (VendingOperations) obj;
            return this.getOption1() != null && this.getOption1().equals(this.getOption2());
        }
        return false;
    }

    //method to implement the menu
    private Hashtable<Integer, String> getItemMap() {
        Hashtable<Integer, String> itemMap = new Hashtable<>();
        itemMap.put(1, "Pizza");
        itemMap.put(2, "Burger");
        itemMap.put(3, "French Fries");
        itemMap.put(4, "Hotdog");
        itemMap.put(5, "Chicken Wings");
        return itemMap;
    }

    //overriding toString method
    @Override
    public String toString() {
        StringBuilder output = new StringBuilder();
        output.append(super.toString()).append("\n");
        if (discountApplied) {
            output.append("You have a discount.\n");
        }
        output.append(String.format("Your total: %.2f\n", totalPrice));
        if (change >= 0) {
            output.append(String.format("You get a return: %.2f\n", change));
        } else {
            output.append("Insufficient funds. Please insert more money.\n");
        }
        return output.toString();
    }
}
