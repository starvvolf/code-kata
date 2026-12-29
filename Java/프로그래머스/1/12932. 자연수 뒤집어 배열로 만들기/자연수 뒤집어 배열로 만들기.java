class Solution {
    public int[] solution(long n) {
       
        
        int length = String.valueOf(n).length();
        int[] answer = new int[length];
        for (int i = length -1 ; i >= 0 ; i--){
            long divisor = (long)Math.pow(10 , i);
            answer[i] = (int)(n / divisor);
            n = n % divisor;
          
        }
        
        
        return answer;
    }
}