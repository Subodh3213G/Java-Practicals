/* 
Name          :- Raj Hasmukhbhai Patel  
Enrollment No :- 230180107048 
Sem           :- 4 
Experiment No :- 3 
Questione No  :- 1
*/
public class StudentNames {
    private static final String[] numberWrord={
    "Zero", "First", "Second", "Third", "Fourth", "Fifth", "Sixth", "Seventh", "Eighth", "Ninth", "Tenth",
   "Eleventh", "Twelfth", "Thirteenth", "Fourteenth", "Fifteenth", "Sixteenth", "Seventeenth", "Eighteenth", "Nineteenth", "Twentieth"
    };

    public static void main(String [] args){
        int count=args.length;
        System.out.println("Number of argument ="+count);
        for(int i=0;i<count;i++){
            String location=(i+1)<=20? numberWrord[i+1]:(i+1) + "th";
            System.out.println((i+1)+": "+location+"Student Name is ="+args[i]);
        }
        
    }
} 