import java.util.*;

class Solution {
    public int solution(int n) {
        int answer = 0;
        
        // 입력 n -> 3진법으로 바꾸고 반대로 뒤집기 -> 10진법
        //3진법 표시 3의 제곱수로 표현..
        //3의 제곱수 대소 비교로 어느 구간인지 파악하고, 뺄수있으면 큰수부터 빼기?
        //자릿수 추출...
        StringBuilder s = new StringBuilder();
        while(n>0){
                s.append(n % 3);
                n = n / 3;
            }
        int index = 0;
        for(int j = s.length()-1; j>=0; j--){
            
            answer += (s.charAt(j)-'0')*(int)Math.pow(3,index);
            index++;
        }
        
        
        
        return answer;
    }
}