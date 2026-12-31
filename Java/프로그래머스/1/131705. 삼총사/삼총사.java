import java.util.*;

class Solution {
    public int solution(int[] number) {
        int answer = 0;
        
        //학생 각자 정수번호 가짐
        //3명 번호 다 더했을때 0이되면 3총사
        // 삼총사를 만드는 경우의 수.
        
        // 1. 세 개 더하면 0이 되어야함.
        // 2. 두개 골라놓고 하나 찾기?
        Arrays.sort(number);
        int i1=0, i2=1,i3=2 ;
        while(i1!=number.length-2){
            while(i2!=number.length-1){
                while(i3!=number.length){
                    if(number[i1]+number[i2]+number[i3]==0){
                        answer ++;
                    }
                    i3++;
                }
                i2++;
                i3=i2+1;
            }
            i1++;
            i2=i1+1;
            i3=i2+1;
        }
        
                    
        
        
        
        
        
        
        
        
        return answer;
    }
}