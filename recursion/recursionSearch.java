public class recursionSearch {
    public static int binarySearch(int a[],int target,int start,int end){
        int mid = (start+end)/2;
        
        while(start<= mid){
        //base
        if (target == a[mid]) {
            return mid;
        }
        //work
        if (target <= a[mid]) {
            return binarySearch(a, target,start,mid-1);
        }
        if (target > a[mid]) {
            return binarySearch(a, target,mid+1,end);
        }

        }
        return -1;
        

        
        
    }
    public static int linearSearch(int a[], int target, int i){
        //base
        while (i<a.length) {
            if (a[i] == target) {
                return i;
            }
            //work
            return (linearSearch(a, target, i+1));  
        }
        return -1;
        
    }

    public static void main(String[] args) {
        int a[] = {5,1,7,2,6,4};
        int target = 10;
        int start = 0;
        int end = a.length - 1;
        int i = 0;
        
        System.out.println(binarySearch(a,target,start,end));
        // System.out.println(linearSearch(a, target,i));
    }

    
}
