class Solution {
    public boolean solution(int x) {
        boolean answer = true;
        
        //x의 자릿수의 합으로 x 가 나뉘어지면 하샤드 수
        
        //자릿수를 구해서 배열에 저장한다
        
        int length = String.valueOf(x).length();
        
        int number = x ;
        int sum = 0;
        for (int i = 0; i < length ; i++){
            int temp = number % 10;
            number = number / 10;
            sum = sum + temp;
        }
        
        
        
        
        // 다 더해서 sum 에넣는다
        
        
        // sum % x == 0이면 true, 아니면 false
        if(x % sum != 0){
            answer = false;
        }
        
        
        
        
        return answer;
    }
}