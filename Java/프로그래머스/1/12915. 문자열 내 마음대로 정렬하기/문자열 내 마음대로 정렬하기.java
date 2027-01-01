import java.util.*;

class Solution {
    public String[] solution(String[] strings, int n) {
        
        // 문자열 인덱스 n번째 글자기준으로 오름차순 정렬
        Arrays.sort(strings,(a,b) ->{
            int result =Character.compare(a.charAt(n), b.charAt(n));
            if (result == 0){
                return a. compareTo(b);
            }
            
            return result;
            
            
        });
        
        
        
        
        
        
        
        
        return strings;
    }
}