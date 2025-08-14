import java.util.*;

public class linkedHashMap {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();

        lhm.put("India", 100);
        lhm.put("US", 10);
        lhm.put("China", 170);

        HashMap<String, Integer> hm = new HashMap<>();

        hm.put("India", 100);
        hm.put("US", 10);
        hm.put("China", 170);

        System.out.println(lhm);
        System.out.println(hm);
    }
    
}
