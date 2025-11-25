package collections;

public interface CustomSet<T> {
    void add(T element);
    boolean contains(T element);
    boolean remove(T element);
    int size();
    boolean isEmpty();
    void clear();
}