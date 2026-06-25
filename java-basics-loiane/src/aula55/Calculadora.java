package aula55;

public enum Calculadora {
    ADICAO('+') {
        @Override
        public double calcular(double n1, double n2) {
            return n1 + n2;
        }
    },
    SUBTRACAO('-') {
        @Override
        public double calcular(double n1, double n2) {
            return n1 - n2;
        }
    },
    DIVISAO('/') {
        @Override
        public double calcular(double n1, double n2) {
            return n1 / n2;
        }
    },
    MULTIPLICACAO('*') {
        @Override
        public double calcular(double n1, double n2) {
            return n1 * n2;
        }
    };

    private char operador;

    Calculadora(char operador) {
        this.operador = operador;
    }

    public char getOperador() {
        return this.operador;
    }

    public abstract double calcular(double n1, double n2);
}
