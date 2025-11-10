import java.util.Scanner;

public class reverse {
    // reverse is just swapping of array of element
     public static void main(String[]args){
        //taking input from user
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int i=0;
        int j=n-1;
        while(i<j) {
            int temp=arr[i];// whhy we cant use arr[i]=arr[j]//arr[j]=arr[i]
            arr[i]=arr[j];
            arr[j]= temp;
            i++;
            j--;
            
        }
        for(int k=0;k<n;k++){
            System.out.println(arr[k]+"");
        }

    }

    
}
