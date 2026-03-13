package Day1;
import java.util.*;
//using sorting approach
public class contains_duplicate_217 {
    public static boolean containsDuplicate(int[] nums) { //1,2,3,1
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]>nums[j]){
                    int temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp; //nums=1,1,2,3
                }
            }
        }
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){ //i=1,j=1 which means there is duplicate
                return true;
            }
        }
        return false;
    }
    public static void main(String[]args){
        int []nums={1,2,3,1};
        boolean result=containsDuplicate(nums);
        System.out.println(result);
    }
}


//package Day1;
//import java.util.*;
////brute force approach
//public class contains_duplicate_217 {
//    public static boolean containsDuplicate(int[] nums) { //1,2,3,1
//            for(int i = 0; i < nums.length; i++){
//                for(int j = i + 1; j < nums.length; j++){
//
//                    if(nums[i] == nums[j]){
//                        return true;
//                    }
//
//                }
//            }
//
//            return false;
//        }
//
//    public static void main(String[]args){
//        int []nums={1,2,3,1};
//        boolean result=containsDuplicate(nums);
//        System.out.println(result);
//    }
//}



//package Day1;
//import java.util.*;
//
////Using HashSet approach
//public class contains_duplicate_217 {
//    public static boolean containsDuplicate(int[] nums) { //1,2,3,1
//        HashSet<Integer>seen=new HashSet<>();
//        for(int i=0;i<nums.length;i++){
//            if(seen.contains(nums[i])){
//                return true;
//            }
//            seen.add(nums[i]);
//        }
//        return false;
//    }
//    public static void main(String[]args){
//        int []nums={1,2,3,1};
//        boolean result=containsDuplicate(nums);
//        System.out.println(result);
//    }
//}



