package collections;

public interface CustomList<T> {
    void add(T element);
    void add(int index, T element);
    T get(int index);
    T remove(int index);
    boolean remove(T element);
    int size();
    boolean isEmpty();
    boolean contains(T element);
    void clear();
}