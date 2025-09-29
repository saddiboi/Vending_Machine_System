import java.util.*;

public class VendingMachine {

    private String Option1;
    private String Option2;
    private Hashtable<Integer, String> items;
    private Scanner scanner = new Scanner(System.in);

    public VendingMachine(){//constructor
        Menu();
        System.out.println("Please enter number: ");
        int key = scanner.nextInt();
        Option1 = items.getOrDefault(key,"not a valid option");}

    public VendingMachine(int value){//overloaded constructor
        Menu();
        if (value == 2){
            System.out.println("Please enter 1st number: ");
            int key1 = scanner.nextInt();
            Option1 = items.getOrDefault(key1,"invalid");
            System.out.println("Please enter 2nd number: ");
            int key2 = scanner.nextInt();
            Option2 = items.getOrDefault(key2,"nothing else.");}
        else {System.out.println("not a valid number");}}

    public void Menu(){//method
        items =  new Hashtable<>(10);
        items.put(1, "Pizza");
        items.put(2, "Burger");
        items.put(3, "French Fries");
        items.put(4, "Hotdog");
        items.put(5, "Chicken Wings");}

    public String getOption1(){ //getter
        return Option1;}

    public String getOption2(){ //getter
        return Option2;}
        
    @Override
    public String toString(){
        if (this.Option2 == null){
            return "Your order is: " + this.Option1;
        }
        return "Your orders are: " + this.Option1 + " and " + this.Option2;
    }
}
