package week2;
class CT{
    int overs;
    void bowling(){
        System.out.println("bumrah is bowling");
    }
}

public class cricket {
    public static void main(String[] args) {
        CT obj=new CT();
        obj.overs=20;
        obj.bowling();
    }
}