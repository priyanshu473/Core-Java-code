import java.util.Scanner;
public class index {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double principal;
        double  rate;
        int timesCompounded;
        int years;
        double amount;
        System.out.print("Enter the principal amount : ");
        principal= scanner.nextDouble();
          System.out.print("Enter the interest rate : ");
        rate= scanner.nextDouble()/100;
         System.out.print("Enter the time compounded per year : ");
        timesCompounded= scanner.nextInt();
         System.out.print("Enter the years : ");
        years= scanner.nextInt();
        amount = principal* Math.pow(1+ rate / timesCompounded, timesCompounded * years);
        System.out.printf("THE amount after %d years is $%.2f",years,amount)  ;
         

         

         

    }
}
