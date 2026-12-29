class Solution {
    public long[] solution(int x, int n) {
        long[] answer = new long[n];
        long sum = x;
        // 정수 x 자연수 n . x부터 시작, x씩 증가하는 숫자를 n개 지나는 리스트를 리턴.
        for (int i = 0; i<n; i++){
            answer[i] = sum;
            sum = sum + x ; 
        }
        
        return answer;
    }
}