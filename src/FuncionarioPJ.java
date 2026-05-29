public class FuncionarioPJ extends Funcionario {

    public FuncionarioPJ(String nome, double salarioBase, Endereco endereco) {
        super(nome, salarioBase, endereco);
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase();
    }
}