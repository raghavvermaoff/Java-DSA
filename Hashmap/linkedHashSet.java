import java.util.*;

public class linkedHashSet {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(5);
        set.add(2);
        set.add(1);
        set.add(7);
        System.out.println(set);

        LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
        lhs.add(5);
        lhs.add(2);
        lhs.add(1);
        lhs.add(7);
        System.out.println(lhs);
    }
    
}
