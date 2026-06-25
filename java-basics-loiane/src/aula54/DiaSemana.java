package aula54;

public enum DiaSemana {
    SEGUNDA(1), TERCA(2), QUARTA(3), QUINTA(4), SEXTA(5), SABADO(6), DOMINGO(7);

    private int dia;

    DiaSemana(int dia) { // Esse construtor é private por padrão!
        this.dia = dia;
    }

    public int getDia() {
        return this.dia;
    }
}
