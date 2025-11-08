// Escreva um código que calcule o valor de tributos de produtos
// os produtos disponíveis devem ser dos seguintes tipos:
// Alimentação, Saúde e Bem e Estar, vestuário e cultura,
// todos os produtos dever ter um meto para retornar o seu valor de imposto
// conforme o seu tipo.
// ALIMENTAÇÃO - 1% || SAÚDE E BEM ESTAR - 1.5% || VESTUÁRIO - 2.5% || CULTURA - 4%

import java.util.Scanner;

public class Main {

    private final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int option = -1;
        CalculoTribultos calculoTribultos = null;

        while (true) {
            System.out.println("=====Escolha o produto para calcular o tributo=====");
            System.out.println("1 - ALIMENTAÇÃO");
            System.out.println("2 - SAÚDE E BEM ESTAR");
            System.out.println("3 - VESTUÁRIO");
            System.out.println("4 - CULTURA");
            //System.out.println("5 - FECHAR O PROGRAMA");
            option = scanner.nextInt();


            if (option == 1) {
                calculoTribultos = CreateAlimentacao();
            } else if (option == 2) {
                calculoTribultos = CreateSaudeBemEstar();
            } else if (option == 3) {
                calculoTribultos = CreateVestuario();
            } else if (option == 4) {
                calculoTribultos = CreateCultura();
            } else {
                System.out.println("****Opção inválida, selecione uma opção válida.****\n");
                continue;
            }

            System.out.println("O valor do tributo é: R$ " + calculoTribultos.getTributos());

            System.out.println("\nDeseja calcular outro tributo? (Y/N): " );
            String continuar = scanner.next().trim().toUpperCase();
            if (!continuar.equals("Y")) {
                System.out.println("Encerrando programa...");
                break;
            }
        }
        scanner.close();
    }
    private static CalculoTribultos CreateAlimentacao() {
        System.out.println("Informe o valor do produto");
        var alim = scanner.nextInt();
        return new Alimentacao(alim);
    }
    private static CalculoTribultos CreateSaudeBemEstar() {
        System.out.println("Informe o valor do produto");
        var sbe = scanner.nextInt();
        return new SaudeBemEstar(sbe);
    }

    private static CalculoTribultos CreateVestuario() {
        System.out.println("Informe o valor do produto");
        var vest = scanner.nextInt();
        return new Vestuario(vest);
    }

    private static CalculoTribultos CreateCultura() {
        System.out.println("Informe o valor do produto");
        var cult = scanner.nextInt();
        return new Cultura(cult);
    }
}
