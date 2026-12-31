class Solution {
    public long solution(int price, int money, int count) {
        long answer = -1;
        //이용료 = price, N번째 이용, N*price
        //count 번 타게 되면 내 money는 얼마가 모자라는가? 
        //등차수열
        //
       
        long amount = (long)price*count*(count+1)/2;
        if(money-amount<0){
            answer = amount - money;
        }
        else{
            answer = 0;
        }
        
        return answer;
    }
}