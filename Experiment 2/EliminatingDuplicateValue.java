import java.util.*;

 class EliminateDuplicateElement
{
     int []eliminateDuplicate (int[] array)
    {
        for(int j=0;j<array.length;j++)
        {
            for(int k=j+1;k<array.length;k++)
            {
                if(array[j]==array[k])
                {
                    for(int m=k;m<array.length-1;m++)
                    {
                        array[m]=array[(m+1)]; 
                    }
                    array[array.length-1]=0;          
                }
            }    
        }
        return array;
    }//eliminateDuplicate()
}//EliminateDuplicateElement

public class EliminatingDuplicateValue
{
    public static void main(String[] args) 
    {
        int n;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        n = sc.nextInt();
        int[] array=new int[n];

        System.out.println("Enter the elements of the array: ");
        for(int i=0;i<array.length;i++)
        {
            System.out.print("Enter the element ["+(i+1)+"] : ");
            array[i]=sc.nextInt();
        }//input array

        System.out.print("\nArray elements are: ");
        for(int i=0;i<array.length;i++)
        {
            System.out.print(array[i]);
            if(i!=(n-1))
            {
                System.out.print(", ");
            }
        }// print array 
         
        EliminateDuplicateElement ede =new EliminateDuplicateElement();
        int [] result=ede.eliminateDuplicate(array);
        System.out.print("\nArray elements are: ");
        for(int i=0;i<result.length;i++)
        {
            System.out.print(result[i]);
            if(i!=(n-1))
            {
                System.out.print(", ");
            }
        }//print result array(after eliminating duplicate value)
    }
}//class end 
