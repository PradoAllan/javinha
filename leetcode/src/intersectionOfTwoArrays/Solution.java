package intersectionOfTwoArrays;

import java.util.ArrayList;
import java.util.HashMap;

public class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashMap<Integer, Integer> seen = new HashMap<>();
        ArrayList<Integer> intersection = new ArrayList<>();

        for (int num: nums1) {
            if (!seen.containsKey(num))
                seen.put(num, 1);
        }

        for (int num: nums2) {
            if (seen.containsKey(num) && seen.get(num) == 1) {
                seen.replace(num, 2);
                intersection.add(num);
            }
            else {
                seen.put(num, 2);
            }
        }

        if (intersection != null)
            return intersection.stream().mapToInt(Integer::intValue).toArray();
        return new int[] {0};
    }
}
