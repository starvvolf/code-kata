class Solution {
    public int solution(String t, String p) {
        int answer = 0;
        
        //숫자로 이루어진 문자열 t, p : t에서 p와 길이가 같은 부분 문자열 중에서 부분 문자열이 나타내는 수가 p가 나타내는 수보다 작거나 같은 것이 나오는 횟수
        
        //1. 다 비교해본다.
        //2. 맨 앞자리끼리 비교해서 크면 제낀다. - 자리수가 너무 크면?
        
        long numP = Long.parseLong(p);
        for (int i=0; i<=t.length()-p.length(); i++){
            long numT = Long.parseLong(t.substring(i,i+p.length()));
            if(numP>=numT){
                answer++;
            }            
        }
        
        
        
        
        
        
        
        return answer;
    }
}