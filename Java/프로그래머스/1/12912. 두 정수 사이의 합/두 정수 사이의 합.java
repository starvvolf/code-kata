class Solution {
    public long solution(int a, int b) {
        long answer = 0;
        //정수 a, b 사이 모든 정수의 합 리턴
        //a,b가 같으면 둘중 아무 수나 리턴, 대소관계 정해지지 않음
        //1. a b 비교, 같으면 바로 출력, 다르면..
        //2. 큰수 - 작은수 + 1  = 더해야하는 수의 개수
        //3. for문 반복 작은수 ~ 큰수 1씩더하면서 합치기
        int big = 0;
        int small = 0;
        if(a==b){
            answer = a;
        }
        
        else if (a>b){
            big = a;
            small = b;
        }
        else if (a<b){
            big = b;
            small = a;
        }
        
        for(int i=small;i<=big;i++){
            answer=answer+i;
            
        }
        
        
        
        
        return answer;
    }
}