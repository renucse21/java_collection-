class PR001 {

    static void frequency(int a[], int n) {
        // for (int i =0;i<n;i++)
        // {
        //     int count=0;
        //     for(int j =0;j<n;j++)
        //         if(a[i]==a[j])
        //             count++;
        //    if(count ==1) System.out.println(a[i]+"->"+count);// unique elements  and all elments
        // }

        //unique elements count && least uniqu element 
        // int uc = Integer.MAX_VALUE;
        // for (int i = 0; i < n; i++) {
        //     int c = 0;

        //     for (int j = 0; j < n; j++) {
        //         if (a[i] == a[j]) {
        //             c++;
        //         }

        //     }
        //     if (c == 1 && a[i] < uc) {
        //         // uc++; count 
        //         uc = a[i];
        
        
        //     /// min number from the  uniqe element
        //     } 
                       

        // }
        // System.out.print("uc " + uc);

        //most repeating number in the array 
        //  int mf=0 , ele=0;
        // for(int i = 0 ;i<n ;i++)
        // {
        //     int c= 0;
        //     for(int j=0;j<n;j++)
        //     {
        //         if(a[i]==a[j])
        //         {
        //             c++;
        //         }
        //     }
        //     if(c>=mf)  // without == stating highest  with  = will retun last of array
        //     {
        //         mf=c;
        //         ele = a[i];
        //     }
        // }
        // System.out.print(mf+"  ele "+ele);

        // Write a Java program to find and display the frequency of each element in an array.
        //         Input:
        // {10, 20, 10, 30, 20, 10}

        // Output:
        // 10 -> 3
        // 20 -> 2
        // 30 -> 1

        // for(int i = 0 ;i<n;i++)
        // {
        //     int t =0,ir=0;
        //     for(int j=0;j<n;j++)
        //         if(a[i]==a[j])
        //             t++;
        //     for(int j=i;j<n;j++)
        //         if(a[i]==a[j])
        //             ir++;
        //     if(t==ir)
        //     {
        //         System.out.println(a[i]+"->"+t);
        //     }

        // }

        // based on the frequency of the element in the array sort the array
          int arrsize =0;
            for(int i = 0; i < n; i++) {
                int conunter = 0;
                for(int j = i; j < n; j++) {
                    if(a[i] == a[j]) {
                        conunter++;
                    }
                }

                if(conunter == 1) {
                    arrsize++;
                }
            }
                
            int values[] = new int[arrsize];
            int count[] = new int[arrsize];
            int index=0;
            for(int i = 0 ;i<n;i++)
                {
                    int t =0,ir=0;
                    for(int j=0;j<n;j++)
                        if(a[i]==a[j])
                            t++;
                    for(int j=i;j<n;j++)
                        if(a[i]==a[j])
                            ir++;
                    if(t==ir)
                    {
                        // System.out.println(a[i]+"->"+t);
                        values[index]=a[i];
                        count[index]=t;
                        index++;
                    }
                }
               
                // System.out.print(Arrays.toString(count));
            for(int i=0 ;i<count.length;i++)
            {
                for(int j =i+1;j<count.length;j++)
                {
                        if(count[i]<count[j])
                        {
                             int temp = count[i];
                             count[i]=count[j];
                             count[j]= temp;

                             int data= values[i];
                             values[i]= values[j];
                             values[j]= data;
                        }
                }

            }

            for(int i=0 ;i<count.length;i++)
            {
                for(int j =i+1;j<count.length;j++)
                {
                        if(values[i] >values[j] && count[i] ==count[j])
                        {
                            
                             int data= values[i];
                             values[i]= values[j];
                             values[j]= data;
                        }
                }

            }
            for(int i=0 ;i<count.length;i++)
            {
                System.out.println(values[i]+" -> "+count[i]);
            }


            
            
    }

    public static void main(String[] args) {
        int a[] = {1, 2, 1, 3, 4, 4, 5, 6, 6, 7, 8, 8,8,8, 9};
        System.out.println("Array elements:");
        frequency(a, a.length);
    }
}
