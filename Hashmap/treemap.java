import java.util.*;

public class treemap {
    public static void main(String[] args) {
        TreeMap<String, Integer> tm = new TreeMap<>();

        tm.put("India", 100);
        tm.put("US", 10);
        tm.put("China", 170);

        HashMap<String, Integer> hm = new HashMap<>();

        hm.put("India", 100);
        hm.put("US", 10);
        hm.put("China", 170);

        System.out.println(tm);
        System.out.println(hm);
    }
    
}
