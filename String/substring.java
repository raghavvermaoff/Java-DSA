public class substring {
    public static String substring (String str, int si, int ei){
        String substr = "";
        for (int i = 0; i < ei; i++) {
            substr += str.charAt(i);
        }
        return substr;
    }

    public static void main(String[] args) {
        //substring
        String str = "HelloWorld";
        int si = 0;
        int ei = 5;
        System.out.println(substring(str, si, ei));

        //inbuilt substring function
        System.out.println(str.substring(0,5));
    }
    
}
