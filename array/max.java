import java.util.Scanner;

public class max {
     public static void main(String[]args){
        //taking input from user
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        //Main logic
        int max=Integer.MAX_VALUE;// intialize as max value which is infinite
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){ // arr[i] value is greater than max value then update it
                arr[i]=max;
            }
            System.out.println(max);
        }
    }


    
}
