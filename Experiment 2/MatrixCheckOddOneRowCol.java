import java.util.Random;

public class MatrixCheckOddOneRowCol
{
    public static void main(String [] args )
    {
        int a[][]=new int[6][6];
        Random rand=new Random();

        //odd row set
        for(int i=0;i<6;i++)
        {
            int oddCount_r=0;
            for(int j=0;j<5;j++)
            {
                a[i][j]=rand.nextInt(2);
                oddCount_r+=a[i][j];
            }  
            a[i][5]=(oddCount_r%2==0)?1:0;
        }

        //odd column set
        for(int j=0;j<6;j++)
        {
            int oddCount_c=0;
            for(int i=0;i<5;i++)
            {
                oddCount_c+=a[i][j];
            }  
            a[5][j]=(oddCount_c%2==0)?1:0;
        } 
        boolean rowOdd=true;
        boolean colOdd=true;
        for(int i=0;i<6;i++)
        {
            int rowCount=0;
            for(int j=0;j<6;j++)
            {
                if(a[i][j]==1)
                {
                    rowCount++;
                }
            }
            if(rowCount%2==0)
            {
                rowOdd=false;
            }
        }//count row odd

        for(int j=0;j<6;j++)
        {
            int colCount=0;
            for(int i=0;i<6;i++)
            {
                if(a[i][j]==1)
                {
                    colCount++;
                }
            }
            if(colCount%2==0)
            {
                colOdd=false;
            }
    
        }//count col odd
        System.out.println("Genereted matrix is :");
        for(int i=0;i<6;i++)
        {
            for(int j=0;j<6;j++)
            {
                System.out.print(a[i][j]+" ");
            }
            System.out.print("\n");
        }
        if(rowOdd && colOdd)
        {
            System.out.println("-->>Every row and column have an odd number's of 1's.");
        }
        else
        {
            System.out.println("-->>Every row and column not have odd number's of 1's.");
        }
        
    }//main()
}//class end 