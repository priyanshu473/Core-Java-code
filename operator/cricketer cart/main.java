import java.util.Scanner;
public class main {

    public static void main(String[] args) {
        
    Scanner scanner= new Scanner(System.in);
    String name;
    int matchodi;
    int matcht20;
    int matchtest;
    double runodi;
    double runt20;
    double runtest;
    double averageodi;
    double averaget20;
    double averagetest;

    System.out.println("NAME OF CRICKETER: ");
    name=scanner.nextLine();
    System.out.println("NUMBER OF MATCH PLAYED IN ODI CRICKET BY :"+ name);
    matchodi=scanner.nextInt();
   System.out.println("NUMBER OF MATCH PLAYED IN T20 CRICKET BY :"+ name);
   matcht20=scanner.nextInt();
    System.out.println("NUMBER OF MATCH PLAYED IN TEST CRICKET BY :"+ name);
    matchtest=scanner.nextInt();
     System.out.println("ToTAL RUNS SCORED  BY " + name + "in " +matchodi + "ining of odi match");
     runodi=scanner.nextDouble();
     System.out.println("ToTAL RUNS SCORED  BY " + name + "in " +matcht20 + "ining of t20 match");
     runt20=scanner.nextDouble();
     System.out.println("ToTAL RUNS SCORED  BY " + name + "in " +matcht20 + "ining of test match");
     runtest=scanner.nextDouble();
    
     averageodi=runodi/matchodi;
     averaget20=runt20/matcht20;
     averagetest=runtest/matchtest;

     System.out.println("AVERAGE OF"+name+"in odi format"+ averageodi);
      System.out.println("AVERAGE OF"+name+"in t20 format"+ averaget20);
 System.out.println("AVERAGE OF"+name+"in TEST format"+ averagetest);





    }
}