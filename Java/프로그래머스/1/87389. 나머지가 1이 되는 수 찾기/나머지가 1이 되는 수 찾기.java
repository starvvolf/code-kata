class Solution {
    public int solution(int n) {
        int answer = 0;
        
        // n % x = 1이 되는 가장 작은 자연수 x
        // j = k * x = n - 1
        // 
        int min = 0 ;
        int j = n - 1;
        for(int i = 1 ; i*i <= j ; i++){
            
            if (i == 1){
                    min = j;
                    continue;
                }
            else if(j%i == 0){
                min = i;
                break;
                
            }
            
        }
        
        
        
        
        answer = min ; 
        return answer;
    }
}