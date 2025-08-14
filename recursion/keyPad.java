public class keyPad {
    final static char[][] L= {{},{},{'a','b','c'},{'d','e','f'},{'g','h','i'},
    {'j','k','l'},{'m','n','o'},{'p','q','r','s'},
    {'t','u','v'},{'w','x','y','z'}};

    public static void letterCombinations(String D){
        int len = D.length();
        if(len==0) {
            System.out.println("");
            return;
        }
        
        bfs(0,len,"",D);
    }
    
    public static void bfs(int i,int len,String s, String D) {
        if(i==len){
            System.out.println(s);
        }
        
        else{
            char[] letters = L[Character.getNumericValue(D.charAt(i))];
            
            for(int j=0; j<letters.length; j++){
                bfs(i+1,len,s+(letters[j]),D);
            }
        }
    }
        public static void main(String args[]){
            letterCombinations("24");
        }
    }

