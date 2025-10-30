public class MaximumSumSubArray {
    public static int maximumSum(int[] nums,int k){
        int currmax=0,max=Integer.MIN_VALUE;
        for(int i=0;i<k;i++){
            currmax+=nums[i];
        }
        max = Math.max(currmax, max);
        for(int i=k;i<nums.length;i++){
            currmax+=nums[i];
            currmax-=nums[i-k];
            max=Math.max(currmax,max);
        }
        return max;
    }
    public static void main(String[] args) {
        int[] arr={2, 1, 5, 1, 3, 2};
        int k=3;
        System.out.println(maximumSum(arr,k));
    }
}
