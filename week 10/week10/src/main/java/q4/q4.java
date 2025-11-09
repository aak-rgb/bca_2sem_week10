package q4;
class ObjectOriented{
    void abstraction(){
        System.out.println("The process of hiding complex details and showing only the"
                + " essential features of an object or concept is called abstraction.");
    }
    void polymorphism(){
        System.out.println("The ability of an object or method to take on multiple forms or behave"
                + " differently based on context is called polymorphism.");
    }
    void inheritence(){
        System.out.println("The mechanism by which one class acquires the properties and behaviors of "
                + "another class is called inheritence.");
    }
}
class JavaLanguage extends ObjectOriented{
    void persistence(){
        System.out.println("The ability of data to outlive the process that created it, "
                + "typically by being stored permanently is called persistence.");
    }
    void interfaces(){
        System.out.println("A contract that defines a set of methods a class "
                + "must implement without specifying their implementation is called interfaces.");
    }
}
public class q4 {
    public static void main(String[] args) {
        JavaLanguage jv= new JavaLanguage();
        jv.abstraction();
        jv.polymorphism();
        jv.inheritence(); jv.persistence(); jv.interfaces();
    }
    
}
