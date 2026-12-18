public class Ternary {
    public static void main(String[] args) {
        // assign grade 
        // if mark > 85 -> 'A'
        // if mark -> 75-85 -> 'B'
        // if mark -> 60-75 -> 'C'
        // if mark -> 50-60 -> 'D'
        // if mark -> 30-50 -> 'E'
        // otherwise 'F'

        int mark = 90;
        char grade;
        
        // if(mark > 85) grade = 'A';
        // else if(mark > 75 && mark <= 85) grade = 'B';
        // else if(mark > 60 && mark <= 75) grade = 'C';
        // else if(mark > 50 && mark <= 60) grade = 'D';
        // else if(mark > 30 && mark <= 50) grade = 'E';
        // else grade = 'F';

        grade  = (mark > 85) ? 'A' : 
            (mark > 75 && mark <= 85) ? 'B' :
            (mark > 60 && mark <= 75) ? 'C' : 
            (mark > 50 && mark <= 60) ? 'D' : 
            (mark > 30 && mark <= 50) ? 'E' : 'F';



        
        

        
       
    }
}
