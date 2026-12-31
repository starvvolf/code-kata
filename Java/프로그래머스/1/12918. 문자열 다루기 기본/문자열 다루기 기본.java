class Solution {
    public boolean solution(String s) {
        
        
        //문자열 길이 4 or 6 인가? 그리고 숫자로만 구성되어있는가? 확인하면 true
        
        if (s.length() ==4 || s.length()==6){
            for (char c:s.toCharArray()){
                if(!Character.isDigit(c)){
                return false;
                }
            }
            return true;
        }
        return false;
                         
    }
}