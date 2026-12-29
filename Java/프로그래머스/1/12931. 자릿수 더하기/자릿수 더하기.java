import java.util.*;

public class Solution {
    public int solution(int n) {
        int answer = 0;
        
        int length = String.valueOf(n).length();
        
        int divisor = (int) Math.pow(10, length-1);
        
            
        for (int i = 1; i <= length; i++ ){    
        answer +=  n / divisor;
        n = n % divisor;
        divisor = divisor / 10;
       
        System.out.println(n);
        System.out.println(divisor);
            
            }
        
                                    
        
        
        
        // [실행] 버튼을 누르면 출력 값을 볼 수 있습니다.
        
        
        return answer;
    }
}