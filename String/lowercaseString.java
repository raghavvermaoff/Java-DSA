public class lowercaseString {
    public static int lowercase(String str){
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if(Character.isLowerCase(str.charAt(i))){
                count++;
            }            
        }
        return count;
    }
    
    public static void main(String[] args) {
        String str = "race";
        char [] chararray = str.toCharArray();
        for (int i = 0; i < str.length(); i++) {
            System.out.print(chararray[i]+" ");
            
        }
    }
}
