import java.util.*;

public class NextGreaterElement {
    public static int[] findNextGreater(int[] nums){
        int[] result=new int[nums.length];
        Stack<Integer> st=new Stack<>();
        for(int i=nums.length-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=nums[i]){
                st.pop();
            }
            result[i]=st.isEmpty()?-1:st.peek();
            st.push(nums[i]);
        }
        return result;
    }
    public static void main(String[] args) {
        int[] arr={4, 5, 2, 25};
        arr=findNextGreater(arr);
        for(int i : arr) System.out.print(i+" ");
    }
}
