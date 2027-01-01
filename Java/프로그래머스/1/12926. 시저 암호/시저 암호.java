class Solution {
    public String solution(String s, int n) {
        String answer = "";
        
        //각 알파벳을 일정한 거리만큼 밀어서 ->>> 다른 알파벳으로 바꾼다. 
        StringBuilder sb = new StringBuilder();
        for(char c : s.toCharArray()){
            if(c <= 'z'&& c >= 'a'){//소문자
                c = (char)((c + n - 'a')%26+'a');  // a ~ z 순환
                sb.append(c);
            }
            else if(c<='Z'&& c>='A'){
                 c = (char)((c + n - 'A')%26+'A');
                sb.append(c);
            }
            else if(c==' '){
                sb.append(c);
            }
            
            
            
        }
        answer = sb.toString();
        return answer;
        
    }
}