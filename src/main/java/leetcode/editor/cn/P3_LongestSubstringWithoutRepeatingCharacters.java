package leetcode.editor.cn;

import java.util.HashMap;
import java.util.Map;

/**
 * [3] 无重复字符的最长子串
 * Strategy: iding Window with Hash Map.
 * Use two pointers (left and right) to define a window.
 * The Hash Map stores the character and its last seen index to achieve O(n) time complexity.
 * Use Math.max to ensure the left pointer never moves backward.
 * @author Pilot Wu
 */
public class P3_LongestSubstringWithoutRepeatingCharacters{
    public static void main(String[] args) {

        Solution solution = new P3_LongestSubstringWithoutRepeatingCharacters().new Solution();
        // TO-DO: Test logic with 5070 Ti power
    }


//leetcode submit region begin(Prohibit modification and deletion)
class Solution {
    public int lengthOfLongestSubstring(String s) {
        int left_pos = 0;   //保存滑动窗口左边界
        int right_pos = 0;  //保存滑动窗口右边界
        int longest_length = 0;     //存放最长字符子串长度
        HashMap<Character, Integer> hashMap = new HashMap<>();
        while (right_pos < s.length()) {
            char c = s.charAt(right_pos);

            // 如果字符出现过，且出现在当前窗口内，则移动左边界（注意用 max 防止 left 回退）
            if (hashMap.containsKey(c)) {
                left_pos = Math.max(left_pos, hashMap.get(c) + 1);
            }

            // 更新该字符最后一次出现的位置
            hashMap.put(c, right_pos);

            // 以当前 right_pos 结尾的窗口长度
            longest_length = Math.max(longest_length, right_pos - left_pos + 1);

            // 右指针前进
            right_pos++;
        }
        return longest_length;
    }

}
//leetcode submit region end(Prohibit modification and deletion)


}