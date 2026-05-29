public class FuncionarioCLT extends Funcionario implements Bonificacao {

    public FuncionarioCLT(String nome, double salarioBase, Endereco endereco) {
        super(nome, salarioBase, endereco);
    }

    @Override
    public double calcularSalario() {
        return getSalarioBase() + 500;
    }

    @Override
    public double calcularBonus() {
        return 300;
    }
}