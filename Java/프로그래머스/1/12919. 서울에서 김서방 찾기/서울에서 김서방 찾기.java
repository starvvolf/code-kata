class Solution {
    public String solution(String[] seoul) {
        String answer = "";
        //스트링배열 seoul의 element 중 Kim의 위치 x를 찾아서 김서방은 x에 있다 반환. Kim은 오직 한번.
        int count = 0;
        for(String element:seoul){
            
            if (element.equals("Kim")){
                answer = "김서방은 "+ count + "에 있다";
                break;
            }
            count++;
        }
        
        
        
        return answer;
    }
}