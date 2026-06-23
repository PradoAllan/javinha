package aula51;

public class MyException extends Exception {

    private int num;
    private int dem;

    public MyException(int num, int dem) {
        super();
        this.num = num;
        this.dem = dem;
    }

    @Override
    public String toString() {
        return "MyException{" +
                "num=" + num +
                ", dem=" + dem +
                '}';
    }
}
