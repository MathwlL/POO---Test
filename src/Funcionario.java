public abstract class Funcionario {

    private String nome;
    private double salarioBase;
    private Endereco endereco;

    public Funcionario(String nome, double salarioBase, Endereco endereco) {
        this.nome = nome;
        this.salarioBase = salarioBase;
        this.endereco = endereco;
    }

    public abstract double calcularSalario();

    public double calcularSalario(double bonus) {
        return calcularSalario() + bonus;
    }

    public String getNome() {
        return nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
                "\nSalário Base: " + salarioBase +
                "\nEndereço: " + endereco;
    }
}