import java.util.*;


class Solution {
    public String solution(String phone_number) {
        String answer = "";
        //전화번호가 문자열 phone_number로 주어짐
        //뒷 4자리 제외하고 *로 가린 문자열 리턴하기
        //전화번호는 4~20자 사이
        //1. 길이를 받는다.
        //2. 4를 뺀다.
        //3. 길이에서 4를 뺀 값 만큼 for문을 돌려서 앞부분부터 *을 넣는다.(4인경우 안돌린다. 5인경우 1번, 20인경우 16번)
        answer = "*".repeat(phone_number.length()-4)+phone_number.substring(phone_number.length()-4);
        
        
        return answer;
    }
}