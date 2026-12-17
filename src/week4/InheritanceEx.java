package week4;
class shankaraiah{
    int height(){
        return 6;
    }
}
class Meghana extends shankaraiah{
    int height(){
        return 7;
    }
}
public class InheritanceEx {
    public static void main(String[] args) {
        Meghana obj=new Meghana();
        obj.height();
        System.out.println(obj.height());
    }
}
/*
Inheritance
acquiring properties and methods from 1 class to another class
total 5
single
multi level
Hierarchical

java doesnot support multiple nad hybrid
*/
