package defaul;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import Conversores.ConversorGenerico;
import Conversores.ConversorEnergetico;
import Conversores.ConversorTermico;
public class defaul {

	public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<ConversorGenerico> lista = new ArrayList<>();

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n===== MENU =====");
            System.out.println("1 - Cadastrar Conversão");
            System.out.println("2 - Listar Conversões");
            System.out.println("3 - Alterar Conversão");
            System.out.println("4 - Deletar Conversão");
            System.out.println("0 - Sair");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:

                    System.out.println("1 - Termico");
                    System.out.println("2 - Energetico");
                    int tipo = scanner.nextInt();

                    System.out.println("Digite o valor de entrada:");
                    double valor = scanner.nextDouble();

                    System.out.println("Unidade de origem:");
                    String origem = scanner.next();

                    System.out.println("Unidade de destino:");
                    String destino = scanner.next();

                    ConversorGenerico conversor;

                    if (tipo == 1) {
                        conversor = new ConversorTermico(valor, origem, destino, "Agora");
                    } else {
                        conversor = new ConversorEnergetico(valor, origem, destino, "Agora");
                    }

                    conversor.calcularConversao();
                    lista.add(conversor);

                    System.out.println("Conversão realizada!");
                    break;

                case 2:

                    for (int i = 0; i < lista.size(); i++) {
                        ConversorGenerico c = lista.get(i);
                        System.out.println(i + " - "
                                + c.getValorEntrada() + " "
                                + c.getUnidadeOrigem() + " = "
                                + c.getValorSaida() + " "
                                + c.getUnidadeDestino());
                    }
                    break;

                case 3:

                    System.out.println("Digite o índice para alterar:");
                    int indiceAlterar = scanner.nextInt();

                    if (indiceAlterar >= 0 && indiceAlterar < lista.size()) {

                        System.out.println("Novo valor:");
                        double novoValor = scanner.nextDouble();

                        lista.get(indiceAlterar).setValorEntrada(novoValor);
                        lista.get(indiceAlterar).calcularConversao();

                        System.out.println("Atualizado com sucesso!");
                    } else {
                        System.out.println("Índice inválido!");
                    }
                    break;

                case 4:

                    System.out.println("Digite o índice para deletar:");
                    int indiceRemover = scanner.nextInt();

                    if (indiceRemover >= 0 && indiceRemover < lista.size()) {
                        lista.remove(indiceRemover);
                        System.out.println("Removido com sucesso!");
                    } else {
                        System.out.println("Índice inválido!");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        scanner.close();
    }
}

