import java.util.*;
public class NumberPermutation {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();
        sc.close();
        System.out.print(permutate(arr));
    }
    public static List<List<Integer>> permutate(int[] arr){
        List<List<Integer>> l=new ArrayList<>();
        permutations(l,new ArrayList<>(),arr);
        return l;
    }
    public static void permutations(List<List<Integer>> l, List<Integer> list, int[] nums) {
        if (list.size() == nums.length) {
            l.add(new ArrayList<>(list));
            return;
        }
        for(int num : nums){
//            if(list.contains(num)) continue;
            list.add(num);
            permutations(l,list,nums);
            list.remove(num);
        }
    }
}
