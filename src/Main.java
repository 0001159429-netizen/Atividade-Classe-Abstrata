public class Main {
    public static void main(String[] args) {
        // Criando um vetor de Funcionarios (polimorfismo)
        Funcionario[] funcionarios = new Funcionario[3];

        funcionarios[0] = new Desenvolvedor("João", 3000, 4);
        funcionarios[1] = new Gerente("Maria", 5000);
        funcionarios[2] = new Desenvolvedor("Carlos", 2800, 2);

        // Exibindo os dados de cada funcionário
        for (Funcionario f : funcionarios) {
            System.out.println("Nome: " + f.getNome());
            System.out.println("Salário Final: R$ " + f.calcularSalario());
            System.out.println("---------------------------");
        }
    }
}