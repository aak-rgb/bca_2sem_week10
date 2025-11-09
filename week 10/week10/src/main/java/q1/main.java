package q1;
class Person{  
    String name;
    int phone;
    public Person(String name, int phone) {
        this.name = name;
        this.phone = phone;
    }   
    class Address{
        int houseNo;
        String street;
        String city;
        String state;
        public Address(int houseNo, String street, String city, String state) {
            this.houseNo = houseNo;
            this.street = street;
            this.city = city;
            this.state = state;
        }        
        void displayAddr(){
            System.out.println("House no: "+ houseNo);
            System.out.println("Street: "+ street);
            System.out.println("city: "+ city);
            System.out.println("State: "+ state);
        }
    }    
    class DateOfBirth{
        String day;
        String month;
        int year;
        public DateOfBirth(String day, String month, int year) {
            this.day = day;
            this.month = month;
            this.year = year;
        }        
        void displayDOB(){
            System.out.println("Day: "+ day);
            System.out.println("Month: "+ month);
            System.out.println("Year: "+ year);
        }
    }   
    void display(Address adr, DateOfBirth dob){
        System.out.println("Name: "+ name);
        System.out.println("Phone no.: "+ phone);
        adr.displayAddr();
        dob.displayDOB();
    }   
}
public class main {
    public static void main(String[] args) {        
        Person p= new Person("Aakriti", 1234567890);
        Person.Address add=  p.new Address(123, "xyz", "Aligarh", "UP");
        Person.DateOfBirth dob = p.new DateOfBirth("sunday", "August", 2006);        
        p.display(add, dob);
    }
}
