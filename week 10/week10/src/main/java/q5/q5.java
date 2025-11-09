package q5;
class ObjectOriented{
    void abstraction(){
        System.out.println("The process of hiding complex details and showing only "
                + "the essential features of an object or concept is called abstraction.");
    }
    void polymorphism(){
        System.out.println("The ability of an object or method to take on "
                + "multiple forms or behave differently based on context is called polymorphism.");
    }
    void inheritence(){
        System.out.println("The mechanism by which one class acquires the "
                + "properties and behaviors of another class is called inheritence.");
        
    }
}
class JavaLanguage extends ObjectOriented{
    void persistence(){
        System.out.println("The ability of data to outlive the process that created "
                + "it, typically by being stored permanently is called persistence.");
    }
    void interfaces(){
        System.out.println("A contract that defines a set of methods a class must implement "
                + "without specifying their implementation is called interfaces.");
    }
}
class Cpp extends ObjectOriented{
    void template(){
        System.out.println("A generic blueprint that allows functions or classes "
                + "to operate with different data types without rewriting code is called template.");
    }
    void friendFunction(){
        System.out.println("A function that is not a member of a class but has "
                + "access to its private and protected members is called friend function.");
    }
}

public class q5 {
    public static void main(String[] args) {
        Cpp cpp= new Cpp();
        cpp.abstraction();
        cpp.polymorphism();
        cpp.inheritence();
        cpp.template();
        cpp.friendFunction();
    }
    
}
