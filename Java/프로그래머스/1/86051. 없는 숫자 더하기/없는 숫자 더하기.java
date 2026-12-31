import java.util.*;

class Solution {
    public int solution(int[] numbers) {
        int answer = -1;
        
        //없는 숫자 더하기
        // 0~9 중 일부가 들어 있는 정수 배열 numbers
        // numbers에 없는 수를 모두 더해서 return하기

        //0~9까지 더하면 45
        //numbers의 합 구해서 45에서 빼기
        int sum = 0;
        for (int number: numbers){
            sum += number;
        }
        answer = 45-sum;
        
        
        
        
        
        
        return answer;
    }
}