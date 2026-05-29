public class Estagiario extends Funcionario {

    public Estagiario(String nome, double salarioBase, Endereco endereco) {
        super(nome, salarioBase, endereco);
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() - 200;
    }
}