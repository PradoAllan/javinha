package twoSum;

import java.util.HashMap;

public class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        // [2, 3, 4] -> 6
        for (int i = 0; i < nums.length; i++) {
            int correctValue = target - nums[i];
            if (map.containsKey(correctValue)) {
//                int[] result = {map.get(correctValue), i};
//                return (result);
                return (new int[] {map.get(correctValue), i});
            }
            map.put(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            for (int j = 1; j < nums.length; j++){
                if (i != j && (nums[i] + nums[j] == target)) {
//                    int[] response = {i, j};
                    return (new int[] {i, j});
                }
            }
        }
        return (new int[] {});
    }
}
