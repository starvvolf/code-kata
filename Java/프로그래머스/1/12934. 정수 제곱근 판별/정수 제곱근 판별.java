class Solution {
    public long solution(long n) {
        long answer = 0;
        
        //양의정수 n = 양의정수 x^2 이면 (x+1)^2 리턴, 아니면 -1 리턴
        
        for (long i = 1; i*i <= n; i++){
            
            //i의 제곱이 n이면 
            // (i+1)^2
            if(n == i*i){
                answer = (i+1)*(i+1);
                break;
            }
            //아니면
            //-1
            if((i+1)*(i+1)>n){
                answer = -1;
                break;
            }
            
        }
        
        
        
        
        
        
        
        
        return answer;
    }
}