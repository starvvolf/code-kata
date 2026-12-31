class Solution {
    public int solution(int[][] sizes) {
        int answer = 0;
        
        //가로길이, 세로길이 2차원배열
        //모든 명함을 수납할 수 있는 가장 작은 지갑 만들어서 크기 return
        //가로, 세로중 큰쪽으로 정렬?
        //큰쪽중 제일큰거 * 작은쪽 중 제일큰거
        int max=1, min=1, maxHeights=1,maxWidths = 1;
        for(int[] size : sizes){
                max = Math.max(size[0],size[1]);
                min = Math.min(size[0],size[1]);
                maxHeights = Math.max(max,maxHeights);
                maxWidths = Math.max(min,maxWidths);
            }         
         return maxHeights*maxWidths;
        }
        

       
    }
