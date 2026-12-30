class Solution {
    public int solution(int num) {
        long n = num;
        
        int answer = 0;
        
        //num이 짝수면 2로 나눈다
        int count=0;
        while(n!=1&&count!=500){ //while 언제까지? num이 1이 아니고, 카운트도 500이 아닐때까지 = 1이거나, 500이면 나간다.
        if (n % 2==0){
            n/=2;
            count++;
        }
        else{
            n=n*3+1;
            count++;
        }
        
        //홀수면 3을 곱하고 1을 더한다
        //1이될때까지 반복한다.
            }
        
        //딱 500번째에 1?
        if(n == 1){
            answer = count;
        }
        else{
            answer = -1;
        }
        
        
        
        return answer;
    }
}