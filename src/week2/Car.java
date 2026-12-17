package week2;
class helo{
    String  carname="swift";
    int model_year=2018;
    void start(){
        System.out.println("car started just now");

    }
    void display(){
        System.out.println("car model is"+carname);
        System.out.println("mode year"+model_year);
    }
}
public class Car {
    public static void main(String[] args) {
        helo obj= new helo();
        obj.display();
        obj.start();


    }
}