import java.util.HashMap;
import java.util.Map;

public class Main {
    
    public static void main(String[] args) {
        
        Map<String, Integer> map = new HashMap<String, Integer>();

        map.put("Akash", 21);
        map.put("Himani", 20);
        map.put("Rohit", 19);
        map.put("Sumit", 25);
        map.put("Aditi", 17);

        // get() gets value from hashmap for corrosponding key
        System.out.println(map.get("Rohit"));

        // updates values of hashmap
        map.put("Akash", 25);

        // removes key if present and returns value for the key
        map.remove("Sumit");

        // checks if value is present
        System.out.println(map.containsKey("Aditi"));
        // System.out.println(map.contains("Aditi"));

        // puts value key is not present
        map.putIfAbsent("Yashika", 69);

        // gets all keys
        System.out.println(map.keySet());
        // gets all values
        System.out.println(map.values());
        // gets all entries
        System.out.println(map.entrySet());

        for (String key : map.keySet()) {
            System.out.printf("Age of %s is %d\n", key, map.get(key));
        }
        System.out.println();
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.printf("Age of %s is %d\n", e.getKey(), e.getValue());
        }
        System.out.println();
        // by using var java automatically determines the data type which is iterated
        for (var e : map.entrySet()) {
            System.out.printf("Age of %s is %d\n", e.getKey(), e.getValue());
        }
    }
}