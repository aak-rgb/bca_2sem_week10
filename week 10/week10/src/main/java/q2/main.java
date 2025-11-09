package q2;
class Edible{   
    static class Fruit{       
        static void fruitDetails(){
            System.out.println("We should eat fruit daily.");
        }
        
        void fruitPackaging(){
            System.out.println("Fruits are being packed.");
        }
    }
    static class Vegetable{
        
        static void vegetableDetails(){
            System.out.println("vegetables are healthy for our body.");
        }
        
        void vegetablePackaging(){
            System.out.println("Vegetables are being packed.");
        }
    }
}
public class main {
    public static void main(String[] args) {
        Edible.Fruit.fruitDetails();
        Edible.Vegetable.vegetableDetails();      
        Edible.Fruit f= new Edible.Fruit();
        f.fruitPackaging();        
        Edible.Vegetable v= new Edible.Vegetable();
        v.vegetablePackaging();
    }   
}
