package binarySearch;

public class Solution {
    public static boolean binarySearch(int[] array, int target) {
        int lo = 0;
        int hi = array.length - 1;
        int mid = 0;

        while (lo <= hi) {
            // mid = (lo + hi) / 2 // Dessa forma podemos ter overflow do MAX INT
            mid = lo + (hi - lo) / 2; // Dessa forma evita overflow do MAX INT

            if (array[mid] == target)
                return true;
            else if (array[mid] > target)
                hi = mid - 1;
            else
                lo = mid + 1;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] array = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20 };

        System.out.println(binarySearch(array, 1)); // Tem que achar
        System.out.println(binarySearch(array, 20)); // Tem que achar
        System.out.println(binarySearch(array, 21)); // Não tem que achar
        System.out.println(binarySearch(array, 3)); // Tem que achar
        System.out.println(binarySearch(array, 19)); // Tem que achar
    }
}
