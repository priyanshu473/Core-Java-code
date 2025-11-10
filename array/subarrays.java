import java.util.Scanner;

public class subarrays {
public static void main(String[]args){
        //taking input from user
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //main logic 
        //int si=0; starting index =0

       // int ei=0; ending index=0;
        for(int si=0;si<n;si++){
            for(int ei=si;ei<n;ei++){
                for(int k=si;k<=ei;k++){
                    System.out.println(arr[k]+" ");
                }
                System.out.println();
            }
        }
    }



    
}
