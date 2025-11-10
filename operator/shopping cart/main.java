import java.util.Scanner;
public class main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        String item;
        double price;
        int quantity;
        char currency= '$';
        double rupees;
        double total;
        System.out.println("What item would you like to buy:  ");
        item=scanner.nextLine();
   System.out.println("what is the price for each: ");
   price=scanner.nextDouble();
   System.out.println("HOw many would you like: ");
   quantity=scanner.nextInt();
   
   total=price*quantity;
   
   System.out.println("\nYou have bought"+ quantity+ " "+item+"/s");
   System.out.println("Your total is" + currency + total);
   rupees= total*85;
   System.out.println("Your TOtal in  rupees is INR:" + rupees);
   



        scanner.close();
    }
}
