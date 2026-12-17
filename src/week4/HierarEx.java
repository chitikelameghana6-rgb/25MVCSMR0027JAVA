package week4;
class Mom{
    int jewellary(){
        return 40000;
    }
    String bike(){
        return "pulsar";
    }
}
class Sister extends Mom{

}
class Brother extends Mom{
    String bike(){
        return "pulsar";
    }
}

public class HierarEx {
    public static void main(String[] args) {
        Sister obj=new Sister();
        obj.jewellary();
        System.out.println(obj.jewellary());

        Brother obj1=new Brother();
        obj1.bike();
        System.out.println(obj.bike());
    }
}
