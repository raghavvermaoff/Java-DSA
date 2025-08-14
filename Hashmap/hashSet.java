import java.util.*;

public class hashSet {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();

        set.add(1);
        set.add(2);
        set.add(3);
        set.add(2);

        System.out.println(set);

        //looping- Using Iterators
        Iterator it = set.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }

        //loop using for or loop
        for (Integer i : set) {
            System.out.println(i);
        }
    }    
}
