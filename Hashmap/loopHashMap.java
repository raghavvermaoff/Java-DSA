import java.util.*;

public class loopHashMap {
    public static void main(String[] args) {
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 10);
        hm.put("US", 150);
        hm.put("Aus", 400);
        hm.put("England", 1840);

        //Iterate
        Set<String> keys = hm.keySet();
        System.out.println(keys);

        for (String k : keys) {
            System.out.println("key="+k+ ",value="+hm.get(k));
        }
    }    
}
