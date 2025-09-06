import java.util.*;

public class MatrixCal
{
    public static void main(String [] args)
    {  
        Scanner sc=new Scanner(System.in); 
        System.out.print("\n####---- Main Menu ----####");
        System.out.print("\n1 -> + (ADD)\n2 -> - (SUBTRACTION)\n3 -> * (MULTIPLICATION)\n4 -> Exit ");
        System.out.print("\n###########################");
        
        int[][] matrix_1 =new int[3][3];
        int[][] matrix_2 =new int[3][3];

        System.out.println("\nEnter the value of matrix 1 :");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                matrix_1 [i][j]=sc.nextInt();
                
            }
        }

        System.out.println("\nEnter the value of matrix 2 :");
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                matrix_2 [i][j]=sc.nextInt();
                
            }
        }
        char y;
        
        do
        {
            System.out.print("Select your choise (1 - 3) :");
            int choise=sc.nextInt();
            
            switch(choise)
            {
                case 1 : 
                        System.out.println("Addition of matrix 1 & matrix 2:");
                        int[][] result_add =new int[3][3];
                        for(int i=0;i<3;i++)
                        {
                            for(int j=0;j<3;j++)
                            {
                                result_add [i][j]=( matrix_1[i][j] + matrix_2[i][j] );
                                System.out.print(result_add[i][j]+"\t");
                            }
                            System.out.print("\n");
                        }
                        break ;

                case 2 : 
                        System.out.println("\nSubtraction of matrix 1 & matrix 2:");
                        int[][] result_sub =new int[3][3];
                        for(int i=0;i<3;i++)
                        {
                            for(int j=0;j<3;j++)
                            {
                                result_sub [i][j]=( matrix_1[i][j] - matrix_2[i][j] );
                                System.out.print(result_sub[i][j]+"\t");
                            }
                            System.out.print("\n");
                        }
                        break ;

                case 3 : 
                        System.out.println("Multiplication of matrix 1 & matrix 2:");
                        int[][] result_mul =new int[3][3];
                        for(int i=0;i<3;i++)
                        {
                            for(int j=0;j<3;j++)
                            {
                                result_mul [i][j]=( matrix_1[i][j] * matrix_2[i][j] );
                                System.out.print(result_mul[i][j]+"\t");
                            }
                            System.out.print("\n");
                        }
                        break ;
                case 4 :
                        return ;
                default :
                        System.out.print("Invalid choise!");
                        break ;
            }
            System.out.print("\nDo you want to continue ? Enter 'Y' or 'y' for continue :");
            y= sc.next().charAt(0);
        }while((y=='Y') || (y=='y'));     
    }
}