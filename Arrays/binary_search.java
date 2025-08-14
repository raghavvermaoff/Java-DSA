//Binary search is for sorted arrays only
public class binary_search {
    public static int binary_search(int a[],int key){
        int start=0, end =a.length-1;
        while (start<=end) {
            int mid =(start+end)/2;
            if(key==a[mid]){
                return mid;
            }
            if(key<a[mid]){
                end=mid-1;
            }
            else{
                start=mid+1;
            }
            
        }return -1;

    }

    public static void main(String[] args) {
        int a[] = {2,4,6,8,10,12,14};
        int key=12;
        System.out.println("index: "+binary_search(a, key));
    }
}

//time complexity for BS-- O(log n of base 2)
//time complexity for LS-- O(n)