import java.util.Arrays;
import java.util.Comparator;

public class maxLengthChainPairs {
    public static void main(String[] args) {
        int pairs[][] = {{5,24}, {39,60}, {5,28}, {27,40}, {50,90}};

        //sorting
        // Lambda function -> short form
        Arrays.sort(pairs, Comparator.comparingDouble(o -> o[1]));

        int chainLen = 1;
        int pairEnd = pairs[0][1]; //last selected pair //chain end

        for (int i = 1; i < pairs.length; i++) {
            if (pairs[i][0] > pairEnd) {
                //pair select
                chainLen++;
                pairEnd = pairs[i][1];
            }            
        }
        System.out.println("max len = " + chainLen);
    }
}
