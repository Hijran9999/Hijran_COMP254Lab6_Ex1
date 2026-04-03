package comp254.lab6;

public class TestSortedMap {
    public static void main(String[] args) {

        SortedTableMap<Integer, String> map = new SortedTableMap<>();

        map.put(10, null);
        map.put(20, "Hello");

        System.out.println("Key 10 exists: " + map.containsKey(10));
        System.out.println("Key 20 exists: " + map.containsKey(20));
        System.out.println("Key 30 exists: " + map.containsKey(30));
    }
}