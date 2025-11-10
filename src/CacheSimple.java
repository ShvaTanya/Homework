import java.util.ArrayList;

public class CacheSimple<T> {
    private final ArrayList<T> list;
    private final int capacity;

    public CacheSimple(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be > 0");
        }
        this.capacity = capacity;
        this.list = new ArrayList<>();
    }

    public void add(T item) {
        list.add(item);
        if (list.size() > capacity) {
            list.remove(0);
        }
    }

    public boolean remove(T item) {
        return list.remove(item);
    }

    public boolean exists(T item) {
        return list.contains(item);
    }

    public T getFirst() {
        return list.isEmpty() ? null : list.get(0);
    }

    public T getLast() {
        return list.isEmpty() ? null : list.get(list.size() - 1);
    }

    public T getItemByIndex(int i) {
        if (i < 0 || i >= list.size()) return null;
        return list.get(i);
    }

    @Override
    public String toString() {
        return list.toString();
    }
}
