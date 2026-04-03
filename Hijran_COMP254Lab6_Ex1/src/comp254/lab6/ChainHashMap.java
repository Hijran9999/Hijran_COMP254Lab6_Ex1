package comp254.lab6;

import java.util.ArrayList;
import java.util.LinkedList;

// ChainHashMap: handles collisions using separate chaining
public class ChainHashMap<K,V> extends AbstractHashMap<K,V> {

    // Array of linked lists (buckets) using AbstractHashMap.Entry
    private LinkedList<AbstractHashMap.Entry<K,V>>[] table;

    // Constructor with custom capacity and load factor
    public ChainHashMap(int cap, double load) {
        super(cap, load);
    }

    // Default constructor
    public ChainHashMap() {
        super();
    }

    // Create empty table
    @SuppressWarnings("unchecked")
    protected void createTable() {
        table = (LinkedList<AbstractHashMap.Entry<K,V>>[]) new LinkedList[capacity];
    }

    // Get value by key
    protected V bucketGet(int h, K k) {
        LinkedList<AbstractHashMap.Entry<K,V>> bucket = table[h];
        if (bucket == null) return null;

        for (AbstractHashMap.Entry<K,V> e : bucket) {
            if (e.getKey().equals(k))
                return e.getValue();
        }
        return null;
    }

    // Insert or update key-value pair
    protected V bucketPut(int h, K k, V v) {
        if (table[h] == null)
            table[h] = new LinkedList<>();

        for (AbstractHashMap.Entry<K,V> e : table[h]) {
            if (e.getKey().equals(k)) {
                V old = e.getValue();
                e.setValue(v); // update value
                return old;
            }
        }

        table[h].add(new AbstractHashMap.Entry<>(k,v));
        n++;
        return null;
    }

    // Remove key-value pair
    protected V bucketRemove(int h, K k) {
        LinkedList<AbstractHashMap.Entry<K,V>> bucket = table[h];
        if (bucket == null) return null;

        for (AbstractHashMap.Entry<K,V> e : bucket) {
            if (e.getKey().equals(k)) {
                V old = e.getValue();
                bucket.remove(e);
                n--;
                return old;
            }
        }
        return null;
    }

    // Return all entries
    public Iterable<AbstractHashMap.Entry<K,V>> entrySet() {
        ArrayList<AbstractHashMap.Entry<K,V>> list = new ArrayList<>();
        for (LinkedList<AbstractHashMap.Entry<K,V>> bucket : table) {
            if (bucket != null)
                list.addAll(bucket);
        }
        return list;
    }
}