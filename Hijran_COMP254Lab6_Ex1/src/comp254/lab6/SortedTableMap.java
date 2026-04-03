package comp254.lab6;

import java.util.ArrayList;

// SortedTableMap: maintains keys in sorted order using ArrayList
public class SortedTableMap<K extends Comparable<K>, V> {

    // Internal table storing entries
    private ArrayList<Entry<K,V>> table = new ArrayList<>();

    // 🔹 Binary search to find index of a key
    // Returns index of key if found, or insertion point if not found
    private int findIndex(K key) {
        int low = 0, high = table.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int comp = key.compareTo(table.get(mid).getKey());

            if (comp == 0)
                return mid;       // key found
            else if (comp < 0)
                high = mid - 1;  // search left half
            else
                low = mid + 1;   // search right half
        }
        return low;               // key not found → insertion point
    }

    // 🔹 containsKey: checks if the key exists in the map
    public boolean containsKey(K key) {
        int j = findIndex(key);

        // key exists if index is within bounds and key matches
        return (j < table.size() && table.get(j).getKey().equals(key));
    }

    // 🔹 put: add or update key-value pair
    public void put(K key, V value) {
        int j = findIndex(key);

        if (j < table.size() && table.get(j).getKey().equals(key)) {
            // Key exists → update value
            table.get(j).v = value;
        } else {
            // Key not found → insert at sorted position
            table.add(j, new Entry<>(key, value));
        }
    }

    // 🔹 Entry class: stores key-value pair
    static class Entry<K,V> {
        K k;
        V v;

        Entry(K key, V value) {
            k = key;
            v = value;
        }

        public K getKey() { return k; }
        public V getValue() { return v; }
    }
}