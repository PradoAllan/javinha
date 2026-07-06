package containsDuplicates;

import java.util.HashMap;

public class Solution {
    public static boolean containsDuplicates(int[] nums) {
        HashMap<Integer, Integer> seen = new HashMap<>();

        for (int num: nums) {
            if (seen.containsKey(num))
                return true;
            seen.put(num, 1);
        }
        return false;
    }
}
