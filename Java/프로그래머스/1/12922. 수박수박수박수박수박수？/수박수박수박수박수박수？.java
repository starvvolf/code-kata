import java.util.*;

class Solution {
    public String solution(int n) {
        String answer = "";
        
        //수박수박수... 같이 패턴을 유지하는 문자열을 리턴하는 함수
        //수/수박/수박수/수박수박/수박수박수
        if(n == 1){
            answer += "수";
        }
        else if(n == 2){
            answer += "수박";
        }
        else{
            if(n%2 == 0){
                for(int i=0;i<n/2;i++){
                    answer +="수박";
                }
            }
            else{
                for(int i=0;i<n/2;i++){
                    answer += "수박";
                }
                answer+="수";
                
            }
        }
        
        
        
        
        
        
        
        
        return answer;
    }
}