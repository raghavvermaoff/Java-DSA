import java.util.*;


public class ActivitySelectWithoutSort {
    public static void main(String[] args) {
        int[] start = {1,3,0,5,8,5};
        int[] end = {2,4,6,7,9,9};
        
        //sorting
        int[][] activities = new int[start.length][3];
        for (int i = 0; i < start.length; i++) {
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }

        // Lambda function -> short form
        Arrays.sort(activities, Comparator.comparingDouble(o -> o[2]));

        //end time basis NOT sorted
        int maxAct = 0;
        ArrayList<Integer> ans = new ArrayList<>();
        
        //first activity
        maxAct = 1;
        ans.add(activities[0][0]);
        int lastEnd = activities[0][2];

        for (int i = 0; i < end.length; i++) {
            if (activities[i][1] >= lastEnd) {
                //activity select
                ans.add(activities[i][0]);
                lastEnd = activities[i][2];
                maxAct++;
            }            
        }
        System.out.println("max activites = " + maxAct);
        for (int i = 0; i < ans.size(); i++) {
            System.out.println("A"+ans.get(i));
        }
    }
}
