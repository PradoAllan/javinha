package aula62;

public class Varargs {
    public static int somar(Integer... nums){
        int total = 0;

        for (int num: nums) {
            total += num;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(somar());
    }
}
