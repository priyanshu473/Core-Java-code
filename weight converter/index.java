import java.util.Scanner;
public class index {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double weight;
        double newWeight;
        int choice;
        System.out.println("Weight conversion Program");
         System.out.println("1:Convert lbs to kgs");
          System.out.println("2:Convert kgs to lbs");
           System.out.println("choose an option: ");
           choice = scanner.nextInt();
           if(choice==1){
            System.out.println("Enter the weight in lbs: ");
            weight= scanner.nextDouble();
            newWeight= weight*0.453592;
            System.out.printf("THE new weight in kgs is: %.1f " ,newWeight);
           } 
          else if(choice==2){
            System.out.println("Enter the weight in kgs: ");
            weight= scanner.nextDouble();
            newWeight= weight*2.20462;
            System.out.printf("THE new weight in lbs is: %.1f " ,newWeight);
           } 
else{
     System.out.printf("that was not a valid choice ");
}
           }
    }


