package comp254.lab6;

import java.util.ArrayList;

// ProbeHashMap uses open addressing with linear probing to handle collisions
public class ProbeHashMap<K,V> extends AbstractHashMap<K,V> {

    // Array of entries (linear probing table)
    private Entry<K,V>[] table;

    // Marker for deleted entries
    private Entry<K,V> DEFUNCT = new Entry<>(null, null);

    // Constructor with custom capacity and load factor
    public ProbeHashMap(int cap, double load) {
        super(cap, load);
    }

    // Default constructor
    public ProbeHashMap() {
        super();
    }

    // Create empty table
    @SuppressWarnings("unchecked")
    protected void createTable() {
        table = (Entry<K,V>[]) new Entry[capacity];
    }

    // 🔹 findSlot: find position for a key
    // Returns index if key found, otherwise -(available + 1)
    private int findSlot(int h, K k) {
        int avail = -1;       // first available slot
        int j = h;

        do {
            if (table[j] == null) {
                // empty slot → store first available
                if (avail < 0) avail = j;
                break;
            } else if (table[j] == DEFUNCT) {
                // deleted slot → candidate for insertion
                if (avail < 0) avail = j;
            } else if (table[j].getKey().equals(k)) {
                return j;     // key found
            }
            j = (j + 1) % capacity;  // move to next slot (linear probing)
        } while (j != h);

        return -(avail + 1);   // key not found → return insertion index
    }

    // Get value by key
    protected V bucketGet(int h, K k) {
        int j = findSlot(h, k);
        if (j < 0) return null;
        return table[j].getValue();
    }

    // Insert or update key-value pair
    protected V bucketPut(int h, K k, V v) {
        int j = findSlot(h, k);

        if (j >= 0) {
            // Key exists → update value
            V old = table[j].getValue();
            table[j] = new Entry<>(k, v);
            return old;
        }

        // Key not found → insert at first available slot
        table[-(j+1)] = new Entry<>(k, v);
        n++;
        return null;
    }

    // Remove key-value pair
    protected V bucketRemove(int h, K k) {
        int j = findSlot(h, k);
        if (j < 0) return null;

        V old = table[j].getValue();
        table[j] = DEFUNCT;  // mark as deleted
        n--;
        return old;
    }

    // Return all entries
    public Iterable<Entry<K,V>> entrySet() {
        ArrayList<Entry<K,V>> list = new ArrayList<>();
        for (Entry<K,V> e : table) {
            if (e != null && e != DEFUNCT)
                list.add(e);
        }
        return list;
    }
}