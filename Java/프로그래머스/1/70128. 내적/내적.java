class Solution {
    public int solution(int[] a, int[] b) {
        int answer = 1234567890;
        
        //길이가 같은 두 1차원 정수 배열 a, b --- a,b의 내적을 return 하기
        //각 항을 서로 곱해서 더한다.
        int sum = 0;
        //최악의 경우 1000*1000*1000 1,000,000,000  
        for(int i = 0 ; i<a.length ; i++){
            sum+=(a[i]*b[i]);
        }
        answer = sum;
        
        
        
        return answer;
    }
}