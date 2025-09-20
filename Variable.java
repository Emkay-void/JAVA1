public class Variable {

    static String name = "Mujtaba";

    boolean isStudent = true;

    public static void main(String[]args){

        int age = 21;
        Variable obj = new Variable();

        System.out.println("My Name is " + name);

        System.out.println("Are you A Student : " + obj.isStudent );
        
        System.out.println("I am " + age + " Years old");
    }
}
