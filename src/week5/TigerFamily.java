
package week5;

class Sherni {
    void eatingGame() {
        System.out.println("Sherni won");
    }
}

class PuliBidda extends Sherni {
    void eatingGame() {
        System.out.println("PuliBidda won");
    }
}

class PulichinnaBidda extends PuliBidda {
    void eatingGame() {
        System.out.println("PulichinnaBidda won");
    }
}

public class TigerFamily {
    public static void main(String[] args) {

        Sherni s = new Sherni();
        PuliBidda p = new PuliBidda();
        PulichinnaBidda c = new PulichinnaBidda();

        s.eatingGame();
        p.eatingGame();
        c.eatingGame();
    }
}
