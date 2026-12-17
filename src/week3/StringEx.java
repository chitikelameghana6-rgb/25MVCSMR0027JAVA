package week3;

public class StringEx {
    public static void main(String[] args) {
        String s="chitikela";
        s=s.concat("megha");
        String a="poojitha";
        System.out.println(s);
        System.out.println(s==a);

        String f=new String("sneha");
        System.out.println(f);

        String b="good";
        String c="good";
        String d=new String("good");
        String e=new String("good");
        System.out.println(b==c); //true
        System.out.println(b.equals(c)); //true
        System.out.println(b==d); //false
        System.out.println(b.equals(d)); //true
        System.out.println(d==e); //false
        System.out.println(d.equals(e)); //true

    }
}

