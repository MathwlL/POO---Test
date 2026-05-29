public class Main {

    public static void main(String[] args) {

        Funcionario[] funcionarios = new Funcionario[3];

        funcionarios[0] = new FuncionarioCLT(
                "João",
                3000,
                new Endereco("Rua A", 10)
        );

        funcionarios[1] = new FuncionarioPJ(
                "Maria",
                5000,
                new Endereco("Rua B", 20)
        );

        funcionarios[2] = new Estagiario(
                "Pedro",
                1500,
                new Endereco("Rua C", 30)
        );

        for (Funcionario f : funcionarios) {

            System.out.println("====================");
            System.out.println(f);

            System.out.println("Salário Final: " +
                    f.calcularSalario());

            if (f instanceof Bonificacao) {

                Bonificacao b = (Bonificacao) f;

                System.out.println("Bônus: " +
                        b.calcularBonus());
            }
        }
    }
}