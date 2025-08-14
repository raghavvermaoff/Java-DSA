import java.util.*;

public class ActivitySelectSorted {
    public static void main(String[] args) {
        int[] start = {1,3,0,5,8,5};
        int[] end = {2,4,6,7,9,9};
        
        //end time basis already sorted
        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();
        
        //first activity
        maxAct = 1;
        ans.add(0);
        int lastEnd = end[0];

        for (int i = 0; i < end.length; i++) {
            if (start[i] >= lastEnd) {
                //activity select
                ans.add(i);
                lastEnd = end[i];
                maxAct++;
            }            
        }
        System.out.println("max activites = " + maxAct);
        for (int i = 0; i < ans.size(); i++) {
            System.out.println("A"+ans.get(i));
        }
    }
}
