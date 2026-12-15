package week11_design_patterns;

import java.util.HashMap;

public class HashMapExample {
    private HashMap<Integer, String> map;

    public HashMapExample() {
        map = new HashMap<>();
        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");
        map.put(4, "D");

        System.out.println(map.get(3));
    }

    static void main() {
        HashMapExample e = new HashMapExample();
    }
}


