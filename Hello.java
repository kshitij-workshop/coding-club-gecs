public class Hello{
    public static void main(String[] args) {
        // write a program to print the person on basis of age

        // if age <= 13 -> child
        // if age >= 13 -> teen
        // if age >= 18 -> adult
        // if age >= 70 -> senior citizen
        int age = -28;

        if(age < 0)
            System.out.println("Not born yet");
        else if(age >=0 && age <= 13) 
            System.out.println("child");
        else if(age > 13 && age <= 18)
            System.out.println("Teen");
        else if(age > 18 && age <= 70)
            System.out.println("Adult");
        else if(age > 70 && age <= 100)
            System.out.println("Senior Citizen");
        else 
            System.out.println("Aapki age ho gyi hai");
        
    }
}
