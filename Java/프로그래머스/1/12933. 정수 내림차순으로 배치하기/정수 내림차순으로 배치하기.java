


class Solution {
    public long solution(long n) {
        long answer = 0;
        
        //자릿수 큰 순으로 배열.
        int length = String.valueOf(n).length();
        long[] arr = new long [length]; 
        
        
        //각 자리마다 내용 뽑기
        for (int i = 0; i< length; i++){
            long num = n % 10;
            n = n / 10; 
            arr[i] = num;
            
        }
        
        for (int i = 0; i < arr.length - 1; i++){
            int minIndex = i;
            
            for(int j = i + 1; j < arr.length; j++){
                if (arr[minIndex]>arr[j]){
                    minIndex = j;
                }
            }
            
            long temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
            
            
        }
        
         for (int i = length - 1; i >=0; i--){
          answer = answer*10 + arr[i];
            
        }
        
        
        return answer;
    }
}