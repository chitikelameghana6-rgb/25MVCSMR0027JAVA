package week4;

class Shankaraiah1 {
    int asset() {
        return 50000;
    }
}

class Me extends Shankaraiah1 {
    int asset() {
        return 600000;
    }
}

public class AssetsEx {
    public static void main(String[] args) {

        Shankaraiah1 obj = new Me();
        System.out.println(obj.asset());

        Me obj1 = new Me();
        System.out.println(obj1.asset());
    }
}