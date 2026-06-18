package aula46;

public interface BancoDados extends SqlDCL, SqlDDL, SqlDML {
    void abrirConexao();
    void fechatConexao();
}
