import java.util.*;
public class java1 {
    
    public static void swap(int arr[],int n)
    {
        for(int i =0;i<n-1; i =i+2)
        {
            //a=a+b-(b=a)
            // arr[i]= arr[i]+arr[i+1]-(arr[i+1]=arr[i]);
            int temp = arr[i];
            arr[i]= arr[i+1];
            arr[i+1]= temp;
            
        }
        
        for(int i=0;i<n ;i++)
        {
            System.out.print(arr[i]);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        swap(arr,n);
      
    }
    
}