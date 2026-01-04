package leetcode.editor.cn;

import java.util.HashMap;
import java.util.Map;

/**
 * [1] 两数之和
 * Strategy: * Strategy: Utilize a HashMap to store the complement of each element during iteration. This allows for O(1) lookup time, reducing the overall time complexity from O(n^2) to O(n).
 * @author Pilot Wu
 */
public class P1_TwoSum{
    public static void main(String[] args) {
        Solution solution = new P1_TwoSum().new Solution();
        // TO-DO: Test logic with 5070 Ti power
        int[] nums = {3,3};
        int target = 6;
        int[] result = solution.twoSum(nums, target);
        System.out.println(java.util.Arrays.toString(result));
    }


//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int[] twoSum(int[] nums, int target) {

        Map<Integer,Integer> hashMap = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++){
            if( hashMap.containsKey( target - nums[i])){
                return new int[]{hashMap.get(target - nums[i]), i};
            }
            hashMap.put(nums[i],i);
    }
        return new int[]{};

    }
}
//leetcode submit region end(Prohibit modification and deletion)


}