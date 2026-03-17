package Day2;

public class remove_duplicate_from_sorted_array_26 {
    public static int removeDuplicates(int[]num){
        int i=0;
        for(int j=1;j<num.length;j++){
            if(num[j]!=num[i]){
                i++;
                num[i]=num[j];
            }
        }
        return num[i];
    }
    public static void main(String[]args){
        int[]num={1,1,2};
        int result=removeDuplicates(num);
        System.out.println(result);
    }
}
