import java.util.Random;
public class main {

    public static void main(String[] args) {

        Random random= new Random();
       // int number1;
        // int number2;
         // int number3;
         boolean isHeads;
         isHeads = random.nextBoolean();
         if(isHeads){
            System.out.println("Heads");
         } 
         else{
            System.out.println("tails");
         }
         System.out.println(
            "🧠 How it works
1️⃣ Random random = new Random();

This creates an object of the Random class.
It allows us to generate random values.

2️⃣ random.nextInt(5)

This generates a random integer between 0 and 4 (inclusive).
Possible values: 0, 1, 2, 3, 4");

    // number1 = random.nextInt(100) + 1;
     
    // number2 = random.nextInt(100) + 1;
     
    // number3 = random.nextInt(100) + 1;

      //  System.out.println(number1);
       //  System.out.println(number2);
        //  System.out.println(number3);



    }
}