package week5;
class MeghanaDad{
    void laddu(){
        System.out.println("MeghanaDad won");
    }
}
class Meghana extends MeghanaDad{
    void laddu(){
        System.out.println("Meghana won");
    }
    void jumka(){
        System.out.println("Charminar");
    }
}
public class RuntimeEx {
    public static void main(String[]args){
//        MeghanaDad obj1=new MeghanaDad();
        Meghana obj2=new Meghana();
        MeghanaDad obj=new Meghana();
        obj.laddu();
        obj2.jumka();
    }
}
/*
MeghanaDad obj = new Meghana();
reference      actual object
 */
