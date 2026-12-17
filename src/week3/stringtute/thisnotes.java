
package week3;

class employee {
    int id;

    employee() {
        this(10);
    }

    employee(int id) {
        this.id = id;
    }

    void callingMethod() {
        System.out.println("calling method");
    }

    void callAnotherMethod() {
        this.callingMethod();
    }
}

public class thisnotes {
    public static void main(String[] args) {

        employee obj = new employee();

        obj.callAnotherMethod();
        obj.callingMethod();

        System.out.println("Employee ID: " + obj.id);
    }
}

/*
In Java, the this keyword refers to the current object.

No.  Usage                  Meaning
1.   this.variable          Access current class variable
2.   this.method()          Call current class method
3.   this()                 Call current class constructor
4.   method(this)           Pass current object to a method
5.   new AnotherClass(this) Pass current object to another constructor
6.   return this            Return current object

Important Rules:
1. this refers to the current object.
2. this cannot be used inside a static method.
3. this() must be the first statement in a constructor.
4. We cannot use both this() and super() as constructor calls
   in the same constructor.
5. this is not a keyword to create a new object.
*/
