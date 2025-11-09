package q7;
class Employee{
    String empName;
    int id;
    Employee(String empName, int id) {
        this.empName = empName;
        this.id = id;
    }     
    class Salary{
        int basic;
        int HRA;
        int PF;
        Salary(int basic, int HRA, int PF) {
            this.basic = basic;
            this.HRA = HRA;
            this.PF = PF;
        }
        void display(){
            System.out.println("Basic is: "+basic);
            System.out.println("HRA is: "+ HRA);
            System.out.println("PF is: "+ PF);
        }
    }
    void displayEmployee(int basic, int HRA, int PF){
        System.out.println("Name is: "+ empName);
        System.out.println("ID is: "+ id);
        
        Salary s= new Salary(basic,HRA,PF);
        s.display();
        
    }  
}
public class main {
    public static void main(String[] args) {
       Employee e= new Employee("aakriti", 3223);
       e.displayEmployee(1, 2, 3);
    }
    
}
