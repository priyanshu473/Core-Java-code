import java.util.Scanner;
public class third {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double radius;
        double circumference;
        double area;
        double volume;

        System.out.print("Enter the radius: ");
        radius=scanner.nextDouble();
        circumference=2 * Math.PI * radius;
        System.out.println("The circumference is : "+ circumference + "cm"); 
        

    }
}
