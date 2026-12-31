class Solution {
    public int[] solution(int n, int m) {
        
        
        // 두수 입력받고 배열 맨앞 최대공약수 뒤에 최소공배수 넣어 반환
        // 약수 -> 제곱수까지만. 최소공배수는?
        int[] answer ={};
        int lcm;
        int gcd = 1;
        //같은경우
        if(n == m){
            return answer = new int[]{n,n};
        }
        //한쪽이 큰경우
        
        int big, small;
        if(n > m){
            big = n;
            small = m;
        }
        else{
            big = m;
            small = n;
        }
        //최대공약수 -> 작은쪽 약수만 끝까지 재면서 큰쪽의 약수인지 체크
        for(int i = 1; i*i<=small; i++){
            if(small%i==0){
                if(big%i==0){
                    if(i>gcd){
                        gcd = i;
                    }
                }
                if(big%(small/i)==0){
                    if((small/i)>gcd){
                        gcd = small/i;
                    }
                }
            }
        }
        //최소공배수.. 4 6 곱해봐야되나?
        lcm = (n*m)/gcd; 
        
        answer = new int[]{gcd,lcm};
        return answer;
    }
}