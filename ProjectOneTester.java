public class ProjectOneTester{
    /*
     * This program is a digital vending machine that asks user to input a number from the menu
     * and dispense the corrosponding item(s). It takes either no value as argument or the int 2 as an
     * arguement where the user can order 2 items. It should return the item(s) the user chose, and then
     * ask the user to pay for the item(s). The user should enters the amount and then it should display
     * the total value of the order and how much the user is getting change in return.
     * 
     * SPECIAL OFFER: It also needs to impliment a discount offer where if you buy the same items together,
     * you will need to pay for only one item.
     * 
     * create a class called VendingMachine where it takes the argument and return the corrosponding
     * item. 
     * Create a child class of the VendingMachine called VendingOperations that is going to handle the 
     * payment methord.
     * 
     */
    public static void main(String[] args) {
        VendingOperations food1 = new VendingOperations();
        System.out.println(food1.toString());
        System.out.println("------------------------------------------------------");
        VendingOperations food2 = new VendingOperations(2);
        System.out.println(food2.toString());
    }
}

/* MENU */
/*
 * 1 ------ Pizza -------------- $9.90
 * 2 ------ Burger ------------- $5.49
 * 3 ------ French Fries ------- $2.64
 * 4 ------ Hotdog ------------- $3.99
 * 5 ------ Chicken Wings ------ $10.24
 */

