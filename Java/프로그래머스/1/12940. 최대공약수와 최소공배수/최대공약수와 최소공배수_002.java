import java.util.*;

class Solution {
    public int[] solution(int n, int m) {
        int[] answer = {};
        
        
        int gcd = 1, lcm =1 ;
    //간결한 풀이
    int big = Math.max(n,m);
    int small = Math.min(n,m);
    
    for (int i =1; i*i<= small; i++){
        if(small % i != 0) continue;
        if(big % i == 0){
            gcd = Math.max(gcd, i);
        }
        
        if(big % (small / i)==0){
            gcd = Math.max(gcd, small/i);
            
        }
    }
        lcm = n*m/gcd;
        return answer=new int[]{gcd, lcm};
        
        
        
    }
}