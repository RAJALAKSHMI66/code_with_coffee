package Day1;
import java.util.*;
//frequency counting approach
public class majority_element_169 {
    public static int majorityElement(int[] nums) {//323
        int visited = -1;
        int maxCount = 0;
        int element = nums[0];
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != visited){
                int count = 1;
                for(int j = i + 1; j < nums.length; j++){
                    if(nums[i] == nums[j]){
                        count++; //3=>2;2=>1
                        nums[j] = visited;
                    }
                }
                if(count > maxCount){
                    maxCount = count;
                    element = nums[i];
                }
            }
        }
        return element; //3
    }
    public static void main(String[]args){
        int []nums={2,2,1,3,3,9,8,3,5,6,3,3,89,78,56,45};
        int result=majorityElement(nums);
        System.out.println(result);
    }
}


//package Day1;
////majority possibility(which is not always possible)
//import java.util.*;
//public class majority_element_169 {
//        public static int majorityElement(int[] nums) {
//            Arrays.sort(nums);
//            return nums[nums.length / 2];
//        }
//
//    public static void main(String[]args){
//        int []nums={3,2,3};
//        int result=majorityElement(nums);
//        System.out.println(result);
//    }
//}




