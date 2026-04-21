package budaqli.generics.learning;

import java.util.List;

public class Storage<T extends Fruit> {
    List<T> item;

    public Storage(List<T> item) {
        this.item = item;
    }

    public List<T> showStorage() {
        return item;
    }

    public void store(T fruit) {
        item.add(fruit);
    }
}
