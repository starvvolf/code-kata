import java.util.*;

class Solution {
    public int[] solution(int n, int m) {
        int[] answer = {};
        
        
        int gcd = 1, lcm =1 ;
    //간결한 풀이
        int a = n;
        int b = m;
        
        while(b!=0){
            int temp = a % b;
            a = b ;
            b = temp;
        }
        gcd = a;
        
        
    
        lcm = n*m/gcd;
        return answer=new int[]{gcd, lcm};
        
        
        
    }
}