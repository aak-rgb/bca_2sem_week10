package q6;
class University{
    String name;
    int rank;
    
    University(String name, int rank){
        this.name=name;
        this.rank=rank;
    }
    void display(){
        System.out.println("The name is: "+ name);
        System.out.println("The rank is: "+ rank);
    }
}
class Faculty extends University{
    String name;
    
    Faculty(String uni, int rank, String name){
        super(uni, rank);
        this.name=name;
    }
    void details(){
        super.display();
        System.out.println("The faculty name: "+name);
    }
}
class Department extends Faculty{
    String name;
    String chairmen;
    
    Department(String uni, int rank, String faculty, String name, String chairmen){
        super(uni, rank, faculty);
        this.name=name;
        this.chairmen=chairmen;
    }
    
    void details(){
        System.out.println("The name of the department is: "+ name);
        System.out.println("The chairperson of the department is: "+ chairmen);
    }
    
    void display(){
        super.details();
        details();
    }
    
}
public class main {

    public static void main(String[] args) {
        Department d= new Department("amu", 10, "science", "cs", "MN");
        d.display();
    }
    
}
