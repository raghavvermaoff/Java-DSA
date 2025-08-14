// public class recursion_practise {
//     public static void occurance(int i, int key, int arr[]){
//         //base condition
//         if (i==arr.length){
//             return;
//         }

//         //kam
//         if (arr[i]==key) {
//             System.out.print(i+" ");
//         }
//         occurance(i+1, key, arr);

//     }
//     public static void main(String[] args) {
//         int i = 0;
//         int arr[] = {3,2,4,5,6,2,7,2,2};
//         int key = 2;
//         occurance(i, key, arr);
//     }
// }

// public class recursion_practise{
//     public static void string(String arr[],int n, String newstr){
//         ///base class
//         if(n<=0){
//             return;
//         }
//         //kam
//         string(arr, n/10, newstr);
//         newstr+=arr[n%10] + " ";      
//         System.out.print(newstr); 
//     }
//     public static void main(String[] args) {
//         int n = 1947;
//         String arr[]={"zero", "one","two","three","four","five","six"
//                         ,"seven","eight","nine"};
//         String newstr = "";
//         string(arr, n, newstr);
//     }
// }

// public class recursion_practise {
//     public static int length(String str){
//         //base class
//         if (str.length()==0){
//             return 0;
//         }
//         //kaam
//         return length(str.substring(1)) + 1;
        
//     }

//     public static void main(String[] args) {
//         String str = "hello";
//         System.out.println(length(str));
//     }
// }

// public class recursion_practise{
//     public static int printSub(String str, int si, int ei, int n){
//         //base class
//         if (n<=0) {
//             return 0;
//         }
//         if (n==1){
//             return 1;
//         }

//         //kaam
//         int res = printSub(str, si+1, ei, n-1) + 
//             printSub(str, si, ei-1, n-1) - printSub(str, si+1, ei-1, n-2);
//         if (str.charAt(si) == str.charAt(ei)) {
//             res++;
//         }
//         return res;
//     }
//     public static void main(String[] args) {
//         String str = "abcab";
//         int n = str.length();
//         System.out.print(printSub(str, 0, n-1, n));
//     }
// }

public class recursion_practise{
    public static void toh(int n,String source, String helper, String destination){
        //base cases
        if(n==1){
            System.out.println("transfer disk"+n+ "from" +source+ "to"+destination);
            return;
        }
        //kaam
        toh(n-1, source, destination, helper);
        
        System.out.println("transfer disk"+n+ "from" +source+ "to"+destination);

        toh(n-1, helper, source, destination);
    
    }

    public static void main(String[] args) {
        toh(2, "A", "B", "C");
    }
}