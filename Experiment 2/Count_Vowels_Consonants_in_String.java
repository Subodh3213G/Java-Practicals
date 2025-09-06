import java.util.*;

public class Count_Vowels_Consonants_in_String
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string:");
        String str = sc.nextLine();
        int Count_Vowels=0;
        int Count_Consonants=0;
        // System.out.println(str);
        for(int i=0;i<str.length();i++)
        {
            char ch = str.charAt(i);
            if( ch== 'a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
            {
               Count_Vowels++;              
            }
            else if((int)ch==32){}//not count space in consonants.
            else
            {
                Count_Consonants++;
            }
        }
        System.out.println("Number of Vowels in the string is: "+Count_Vowels);
        System.out.println("Number of Consonants in the string is: "+Count_Consonants);

    }
}