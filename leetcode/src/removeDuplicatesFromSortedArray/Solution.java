package removeDuplicatesFromSortedArray;

public class Solution {
    public int removeDuplicates(int[] nums) {
        int i = 0;
        int j = 1;

        for (; i < nums.length && j < nums.length; ) {
            if (nums[i] == nums[j]) // Andamos com o ponteiro J para o proximo valor
                j++;
            else { // Andamos com o ponteiro I uma casa para a direita e atribuimos o novo valor
                i++;
                nums[i] = nums[j];
                j++; // Depois andamos com o J novamente para a direita
            }
        }
        return i + 1; // Adicionamos + 1 para indicar quantos elementos temos em contagem humana (sem ser indice)
    }
}
