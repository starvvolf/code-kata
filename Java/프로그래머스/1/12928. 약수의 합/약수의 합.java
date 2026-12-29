class Solution {
    public int solution(int n) {
        int answer = 0;
        
        //약수?
        // 제곱근 까지만
        // 제곱수가 아닌경우?           k^2<n<(k+1)^2 성립해서 상관없다
        
        for (int i = 1; i*i <= n; i++){
            if(n%i == 0){
                answer += i;
                
                 if(n/i!=i){
                    answer += n/i;
                }
            }    
           
            
            
        }
        
        
        
        return answer;
    }
}