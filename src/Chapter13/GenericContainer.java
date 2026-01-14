package Chapter13;

public class GenericContainer<T> {

    private T[] items;
    private int count = 0;

    @SuppressWarnings("unchecked")
    public GenericContainer(int size) {
        items = (T[]) new Object[size];
    }

    public void addItem(T item) {
        if (count < items.length) {
            items[count++] = item;
        }
    }

    public void printItems() {
        for (int i = 0; i < count; i++) {
            System.out.println(items[i]);
        }
    }

    public <E extends Number> double sum(E[] array) {
        double total = 0.0;
        for (E e : array) {
            total += e.doubleValue();
        }
        return total;
    }
}
