

package q8;

class Shape{
    void area(int side){
        System.out.println(side*side);
    }
    void area(int length, int breadth){
        System.out.println(length*breadth);
    }
    void area(double radius){
        System.out.println((Math.PI)*radius*radius);
    }
}
public class main {
    public static void main(String[] args) {
       Shape s1= new Shape();
       s1.area(5);
       
       Shape s2= new Shape();
       s2.area(2, 3);
       
       Shape s3= new Shape();
       s3.area(3.0);
    }
    
}
