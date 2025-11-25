package collections;

public class CustomHashSet<T> implements CustomSet<T> {
    private CustomMap<T, Object> map;
    private static final Object PRESENT = new Object();

    public CustomHashSet() {
        map = new CustomMap<>();
    }

    @Override
    public void add(T element) {
        map.put(element, PRESENT);
    }

    @Override
    public boolean contains(T element) {
        return map.containsKey(element);
    }

    @Override
    public boolean remove(T element) {
        return map.remove(element) != null;
    }

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public boolean isEmpty() {
        return map.isEmpty();
    }

    @Override
    public void clear() {
        map.clear();
    }
}