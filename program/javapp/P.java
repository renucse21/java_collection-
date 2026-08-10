/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/

public class Pattern
{
	public static void main(String[] args) {
	    String a= "abcde";
	    
	    char arr[] = a.toCharArray();
	    int n = arr.length; 
	   
	    
		 for(int i =n;i>0;i--)
        {
            for(int j=0;j<i;j++)
            {
                System.out.print(arr[j]+" ");
            }
         
            
            
             for(int k=1; k<=4*(n-i)-2; k++ )
            {
                System.out.print(" ");
            }
            
            // for(int k=1;k<n-i;k++ )
            // {
            //     if(i==n)
            //     break;
            //     else
            //     {
            //         System.out.print("22");
            //     }
            // }

            for(int h=i-1;h>=0;h--)
            {
                if(h==n-1)
                continue;
                System.out.print(arr[h]+" ");
            }
                           System.out.println();
        }
        
        //bottem
        
        for(int i =1;i<n;i++)
        {
            for(int j=0;j<=i;j++)
            {
                System.out.print(arr[j]+" ");
            }
         
            for(int k=1; k<=4*(n-i-1)-2; k++){
                System.out.print(" ");
            }

            for(int h=i;h>=0;h--)
            {
                if(h==n-1)
                continue;
                System.out.print(arr[h]+" ");
            }
            
            System.out.println();
        }
	}
}