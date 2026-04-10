package az.budaqli;

class ClassWithPrivateConstructor {
    int var1;
    String var2;

    private ClassWithPrivateConstructor(int var1, String var2) {
        this.var1 = var1;
        this.var2 = var2;
    }

    public ClassWithPrivateConstructor() {}
}

class TheSubClass extends ClassWithPrivateConstructor {}

class PrivateClassTest {
    public void publicMethod() {
        System.out.println("Public method");
    }
}

public class Main {
    public static void testMethod(String ... args) {
        for (String s : args)
            System.out.println(s);
    }

    public static void main(String[] args) {
        testMethod("Salam","Ay","Oglan");
    }
}

//primitiv tipler hamisinin default valuesi var, wrapper classlarin ise yox -> int=0, boolean false, ve s.
//wrapper classlar ise default olaraq null verir
//array as parameter using ... -> method(String ... args){logic}
//instanceof vs getclass()

