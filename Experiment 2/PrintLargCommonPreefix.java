import java.util.*;

public class PrintLargCommonPreefix
{
    public static void main(String [] args)
    {
        Scanner sc =new Scanner(System.in);
        System.out.print("Enter the first String :");
        String s1=sc.nextLine();
        System.out.print("Enter the second String :");
        String s2=sc.nextLine();

        char[] result =new char[s1.length()];
        System.out.print("The common preefix of two strings is : ");
        for(int i=0;i<s1.length();i++)
        {
            if(s1.charAt(i)==s2.charAt(i))
            {
                result[i]=s1.charAt(i);
                System.out.print(result[i]);
            }

            else
            {
                break;
            }
        }

    }
}