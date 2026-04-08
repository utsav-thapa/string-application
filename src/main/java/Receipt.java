public class Receipt {
    public static void main(String[] args) {
        String itemName = "candles";
        double price = 4.99;
        int quantity = 10;
        System.out.println("The price of "+ quantity +" " + itemName + " is " + Math.round(price * quantity));
    }
}
