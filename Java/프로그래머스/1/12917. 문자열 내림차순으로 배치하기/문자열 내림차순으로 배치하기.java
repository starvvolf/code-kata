import java.util.*;


class Solution {
    public String solution(String s) {
        String answer = "";
        
        //s는 영문 대소문자. 대문자가 소문자보다 작다.
        //s를 큰것부터 작은순으로 정렬한다.
        //아스키코드 abcABC ->  cbaCBA
        //소문자 + 대문자 형식으로 나눈뒤 각각 정렬해서 붙인다.
        //역순으로 정렬하면 자동으로 된다...
        
        char[]arr = s.toCharArray();
        Arrays.sort(arr);
        answer = new StringBuilder(new String(arr))
            .reverse()
            .toString();
        
        
        
        return answer;
    }
}