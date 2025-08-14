//Hamming weight concept
// to take end(&) in bits of a number n and n-1 to remove setbits(1) to count
//no to setbits
public class bitsFlip {
    public static int minbitsFlip(int start, int end){
        int n = start ^ end;
        int setbBits = 0;
        while (n!=0) {
            n = n & (n-1); //to remove setbits(1) one by one
            setbBits++;
            
        }
        return setbBits;
    }
    public static void main(String[] args) {
        int start = 10;
        int end = 7;
        System.out.println(minbitsFlip(start, end));
    }
}
