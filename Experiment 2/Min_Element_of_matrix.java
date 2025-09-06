import java.util.*;

class MinimumElement
{
    int[] MinElement(int[][] matrix,int r,int c) 
    {
        int temp;
        int min_i_index=0;
        int min_j_index=0;
        temp=matrix[0][0];
        for(int i=0;i<r;i++)
        {
            for(int j=0;j<c;j++)
            {
                if(temp>matrix[i][j])
                {
                    min_i_index=i;
                    min_j_index=j;
                    temp=matrix[i][j];
                }
            }//for loop for j
            temp=matrix[min_i_index][min_j_index];
        }//for loop for i
        int MinAndIndices[]={temp,min_i_index,min_j_index};
        return MinAndIndices;
            
    }//MinElement()
}//class MinimumElement
        
public class Min_Element_of_matrix
{      
    public static void main(String[] args) 
    {
        int row,col;
        Scanner sc = new Scanner(System.in);

        System.out.print("\nEnter the number of rows: ");
        row = sc.nextInt();
        System.out.print("Enter the number of columns: ");
        col = sc.nextInt();
        int[][] matrix = new int[row][col];

        MinimumElement min =new MinimumElement();

        System.out.println("\nEnter the value of matrix: ");
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                matrix[i][j]=sc.nextInt();
            }
        }//input matrix

        System.out.println("The Matix is:");
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                System.out.print(matrix[i][j]+"\t");
            }
            System.out.print("\n");
        }//print matrix

        int result [] =min.MinElement(matrix,row,col);
        System.out.println("Minimum element is : matrix["+result[1]+"]["+result[2]+"] = "+result[0]);  

    }//main()
}//class end 