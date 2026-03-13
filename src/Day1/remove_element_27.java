package Day1;
import java.util.*;
//for loop approach
public class remove_element_27 {
    public static int removeElement(int[]nums,int val){  //nums=[3,2,2,3];val=3
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){ //nums[0]=3 which is (3!=3) false statement skipped ; nums[1]=2 which is(2!=3) true condition satisfies
                nums[count]=nums[i]; //nums[0]=1;nums[1]=2
                count++;
            }
        }
        return count; // output : 2
    }
    public static void main(String[]args){
        int []nums={3,2,2,3};
        int val=3;
        int result=removeElement(nums,val);
        System.out.println(result);
    }
}


//package Day1;
//import java.util.*;
////two pointer approach
//public class remove_element_27 {
//    public static int removeElement(int[]nums,int val){  //nums=[3,2,2,3];val=3
//        int i=0;
//        int n=nums.length;
//        while(i<n){
//            if(nums[i]==val){
//                nums[i]=nums[n-1]; //to store the elements to be removed in last
//                n--;
//            }
//            else{
//                i++;
//            }
//        }
//        return n; // output : 2
//    }
//    public static void main(String[]args){
//        int []nums={3,2,2,3};
//        int val=3;
//        int result=removeElement(nums,val);
//        System.out.println(result);
//    }
//}

