import java.util.*;

class Solution {
    public int solution(int[] number) {
        int answer = 0;
        
        //학생 각자 정수번호 가짐
        //3명 번호 다 더했을때 0이되면 3총사
        // 삼총사를 만드는 경우의 수.
        
        // 1. 세 개 더하면 0이 되어야함.
        // 2. 두개 골라놓고 하나 찾기?
        Arrays.sort(number);
        
        for(int i = 0;i < number.length-2 ;i++){
            int left = i+1;
            int right = number.length-1; //초기설정
            
            while(left<right){
                int result = number[i]+number[left]+number[right];
                if (result < 0){
                    left ++;
                }
                else if (result > 0){
                    right--;
                }
                else if (result == 0){
                    
                    int leftc = 1;
                    int rightc = 1;
                    while(left<right){
                        if(number[left]==number[right]){
                            answer+=(right-left+1)*(right-left)/2;
                            break;
                        }
                        
                        else if(number[left]==number[left+1]){
                            left++;
                            leftc++;
                        }
                        else if(number[right]==number[right-1]){
                            right--;
                            rightc++;
                        }
                        else{
                            answer+=leftc*rightc;
                            break;
                        }
                    }
                    if(number[left]==number[right]){
                        break;
                    }
                    right--;
                    left++;
                    
                    }
                    

                }
            }
        return answer;
        }
        
    
    }

