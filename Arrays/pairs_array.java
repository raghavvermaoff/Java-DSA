public class pairs_array {
    public static void pairs(int a[]){
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                if(i!=j && i<j){
                    System.out.print("("+a[i]+","+a[j]+") ");
                }
                
            }System.out.println();
            
        }System.out.println("none");
    }     

    public static void main(String[] args) {
        int a[]={2,4,6,8,10};
        pairs(a);

    }

}
