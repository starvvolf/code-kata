import java.util.*;

class Solution {
    public int[] solution(int[] arr) {
        
        // arr : 정수를 저장한 배열
        // arr에서 가장 작은 수를 제거한 배열 리턴하기.
        // 빈 배열의 경우 -1 리턴.
        // 1. arr이 길이 1이면 -1 리턴하기
        // 2. arr을 내림차순으로 정렬하고 마지막 항(arr[length-1])빼서 리턴하기.
        // 정렬이 아니네.
        // 작은수만 빼는거네.
        int[] answer;
        
        if (arr.length == 1){
            answer = new int[]{-1};
        } 
        else{
            int minIndex = 0;
            for(int i=0; i<arr.length; i++){
                if (arr[i]<arr[minIndex]){
                    minIndex = i;}
            }
                    
                    
            answer = new int[arr.length-1];
            
            int index = 0;
            for(int j=0; j<arr.length; j++){
                if(j == minIndex){
                    continue;
                }
                answer[index] = arr[j];
                index++;
                }
                
            
                }
            
              
    return answer;
        
        
    }
}