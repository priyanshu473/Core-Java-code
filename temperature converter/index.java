import java.util.Scanner;
public class index {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
double temp;
double newTemp;
String unit;
System.out.print("Enter the temperature: ");
temp= scanner.nextDouble();
System.out.print("CONVERSION  TO CELSIUS OR FARENHEIT? (C OR F): ");
unit = scanner.next().toUpperCase();
// (condition) ? true : false
newTemp=(unit.equals("C")) ? (temp-32)*5/9 : (temp*9/5) +32;
System.out.println(newTemp + ""+ unit);





    }
}
