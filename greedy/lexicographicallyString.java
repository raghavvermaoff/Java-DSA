public class lexicographicallyString {
    public static String getSmallestString(int N, int K) {
        char[] result = new char[N];

        for (int i = N - 1; i >= 0; i--) {
            // pick the largest possible value <= 26 and <= K - minimum needed for remaining positions
            // But here, since we're going from right to left, minimum needed for remaining positions is 1 * i
            int val = Math.min(26, K - i);  
            // val can't be less than 1, because each character must be at least 'a'
            if (val < 1) val = 1;

            result[i] = (char) ('a' + val - 1);
            K -= val;
        }

        return new String(result);
    }

    public static void main(String[] args) {
        System.out.println(getSmallestString(5, 42)); // aamz
        System.out.println(getSmallestString(3, 25)); // aaw
    }
}
