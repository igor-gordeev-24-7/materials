package EXCEPTIONS.classWork;

import java.util.HashMap;
import java.util.Map;

public class Task3 {

    public static void reversMap() {
        Map<Integer, String> map = Map.of(1, "один",2, "два", 3,"три");
        Map<String, Integer> newMap = new HashMap<>();

        for (Map.Entry<Integer, String> mapItem : map.entrySet()) {
            newMap.put(mapItem.getValue(), mapItem.getKey());
        }

        System.out.println("Map -" + map);
        System.out.println("ReversMap -" + newMap);
    }

    public static void main(String[] args) {
        reversMap();
    }
}
