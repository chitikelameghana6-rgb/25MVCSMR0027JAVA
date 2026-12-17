package week2;
class students{
    int id;
    String name;

    students(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

public class obj_class {
    public static void main(String[] args) {
        students obj=new students(10,"meghana");
        System.out.println(obj.id);
        System.out.println(obj.name);
    }
}