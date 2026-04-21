package budaqli.generics.learning;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Apple apple = new Apple();
        Storage<Orange> storage = new Storage<>(new ArrayList<>());
        storage.store(new Orange());
        storage.store(new Orange());
        System.out.println(storage.showStorage());
    }
}
