package comp254.lab6;

import java.util.ArrayList;

// AbstractHashMap: base class for hash maps with resizable table and user-defined load factor
public abstract class AbstractHashMap<K,V> {

    protected int n = 0;          // number of entries in the map
    protected int capacity;        // current capacity of table
    protected double maxLoadFactor;// maximum load factor before resizing

    // Constructor with custom capacity and load factor
    public AbstractHashMap(int cap, double loadFactor) {
        capacity = cap;
        maxLoadFactor = loadFactor;
        createTable();             // initialize the table
    }

    // Default constructor
    public AbstractHashMap() {
        this(11, 0.5);
    }

    // Abstract methods → implemented by subclasses
    protected abstract void createTable();
    protected abstract V bucketGet(int h, K k);
    protected abstract V bucketPut(int h, K k, V v);
    protected abstract V bucketRemove(int h, K k);
    public abstract Iterable<Entry<K,V>> entrySet();

    // Returns number of entries
    public int size() {
        return n;
    }

    // Check if map is empty
    public boolean isEmpty() {
        return n == 0;
    }

    // Get value by key
    public V get(K key) {
        return bucketGet(hashValue(key), key);
    }

    // Put key-value pair
    public V put(K key, V value) {
        V answer = bucketPut(hashValue(key), key, value);

        // Resize if load factor exceeded
        if (n > capacity * maxLoadFactor) {
            resize(2 * capacity);
        }
        return answer;
    }

    // Remove key-value pair
    public V remove(K key) {
        return bucketRemove(hashValue(key), key);
    }

    // Hash function
    private int hashValue(K key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    // Resize table and rehash all entries
    private void resize(int newCap) {
        ArrayList<Entry<K,V>> buffer = new ArrayList<>();

        for (Entry<K,V> e : entrySet()) {
            buffer.add(e);
        }

        capacity = newCap;
        createTable();
        n = 0;

        for (Entry<K,V> e : buffer) {
            put(e.getKey(), e.getValue());
        }
    }

    // Entry class
    protected static class Entry<K,V> {
        private K k;
        private V v;

        public Entry(K key, V value) {
            k = key;
            v = value;
        }

        public K getKey() { return k; }
        public V getValue() { return v; }

        // Setter for value → allows updating in subclasses
        public void setValue(V value) { v = value; }
    }
}