class Solution {
    public long solution(int price, int money, int count) {
        long answer = -1;
        //이용료 = price, N번째 이용, N*price
        //count 번 타게 되면 내 money는 얼마가 모자라는가? 
        //등차수열
        //
        long amount = 0;
        for(int i=1; i<=count;i++){
            amount += price*i;
        }
        if(money-amount<0){
            answer = amount - money;
        }
        else{
            answer = 0;
        }
        
        return answer;
    }
}