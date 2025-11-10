import java.util.Scanner;

public class sum {
    public static void main(String[]args){
        //taking input from user
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        // main logic
        int sum=0; // intialize sum =0
        for(int i=0;i<arr.length;i++){
            sum=sum+arr[i];
        }
    System.out.println(sum);
    }
}
