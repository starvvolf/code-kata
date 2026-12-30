import java.util.*;

class Solution {
    public int solution(int[] absolutes, boolean[] signs) {
        int answer = 123456789;
        
        //absolutes는 정수들의 절댓값을 담은 정수 배열
        //signs는 정수들의 부호를 차례대로 담은 배열
        //실제 정수의 합을 구해서 리턴.
        int length = absolutes.length;
        int sum = 0;
        int num = 0;
        for(int i=0; i<length; i++){
            
            if (!signs[i]){
            num = -absolutes[i];
            }
            else{
            num = absolutes[i];
            }
            
            sum += num;
            
        }
        
        return sum;
    }
}