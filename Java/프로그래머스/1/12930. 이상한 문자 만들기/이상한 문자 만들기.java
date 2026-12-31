class Solution {
    public String solution(String s) {
        String answer = "";
        //s는 한개 이상의 단어, 각 단어는 하나 이상의 공백문자. 각 단어의 짝수번째 알파벳 -> 대문자 홀수번째 알파벳->소문자
        StringBuilder sb = new StringBuilder();
        int index = 0;
        for (int i = 0; i<s.length(); i++)
        {
            if(s.charAt(i)==' '){
                sb.append(s.charAt(i));
                index = 0;
                continue;
            }
            
            if(index%2==0){//짝수면 대문자
                sb.append(Character.toUpperCase(s.charAt(i)));
                
            }
            else {
                sb.append(Character.toLowerCase(s.charAt(i)));
                
            }
            index++;
        }
        
        
        
        return answer = sb.toString();
    }
}