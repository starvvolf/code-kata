import java.util.*;

class Solution {
    public int[] solution(int[] array, int[][] commands) {
        
        
        //command는 [i,j,k]를 원소로 갖는 2차원 배열
        //array의 i번째 숫자부터 j번째 숫자까지 자르고 정렬 후 k번째에 있는 수를 구한다.
        //array를 받는다
        //command length만큼 i j k 받는 루프
        int index = 0;
        int [] result =new int[commands.length]; 
        for(int[] command : commands){
            int i = command[0]-1;
            int j = command[1];
            int k = command[2]-1;
            int [] arr = Arrays.copyOfRange(array,i,j);
            Arrays.sort(arr);
            result[index] = arr[k];
            index ++;
        }
        
        
        
        
        
        
        return result;
    }
}