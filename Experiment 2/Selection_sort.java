import java.util.*;

public class Selection_sort
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        int a[]=new int[10];
        System.out.println("\n<<----Enter the elements of array---->>");
        for(int i=0;i<10;i++)
        {
            System.out.print("Enter the "+(i+1)+" number :");
            a[i]=sc.nextInt();
        }

        System.out.print("The Original Array is :");
        for(int i=0;i<10;i++)
        {
            System.out.print(a[i]);
            if(i!=9)
            {
                System.out.print(", ");
            }
        }//end i for loop 

        int temp;
        for(int i=0;i<9;i++)
        {
            for(int j=i+1;j<10;j++)
            {
                if(a[i]>a[j])
                {
                    temp=a[i];
                    a[i]=a[j];
                    a[j]=temp;
                }
            }//end j for loop
        }//end i for loop

        System.out.print("\nThe sorted Array is :");
        for(int i=0;i<10;i++)
        {
            System.out.print(a[i]);
            if(i!=9)
            {
                System.out.print(", ");
            }
        }//end i for loop  

    }//main()
}//end