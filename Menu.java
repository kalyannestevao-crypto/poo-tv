
package televisores;

import java.util.Scanner;

public class Menu {
    private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Tv tv = new Tv();

        int opcao = -1;

        do {
            exibirMenu(tv);
            opcao = lerOpcao();

            boolean tvEstaLigada = tv.getLigada();

            if (tvEstaLigada == false) {
                if (opcao == 1) {
                    tv.ligarDesligar();
                } else if (opcao == 0) {
                    System.out.println("Encerrando o programa...");
                } else {
                    System.out.println("A TV está desligada. Ligue a TV primeiro.");
                }
                continue;
            }

        
            executarOpcao(tv, opcao);

        } while (opcao != 0);

        sc.close();
    }

    public static void exibirMenu(Tv tv) {
        System.out.println("\n=========== MENU DA TV ===========");

        boolean tvLigada = tv.getLigada();

        if (tvLigada == false) {
            System.out.println("A TV está desligada. Escolha uma opção:");
            System.out.println("1 - Ligar TV");
            System.out.println("0 - Sair");
        } else {
            System.out.println("1 - Desligar TV");
            System.out.println("2 - Adicionar Canal");
            System.out.println("3 - Remover Canal");
            System.out.println("4 - Próximo Canal");
            System.out.println("5 - Canal Anterior");
            System.out.println("6 - Escolher Canal");
            System.out.println("7 - Aumentar Volume");
            System.out.println("8 - Diminuir Volume");
            System.out.println("9 - Listar Canais");
            System.out.println("10 - Ver Informações da TV");
            System.out.println("0 - Sair");
        }
    }

    public static int lerOpcao() {
        System.out.print("Escolha uma opção: ");
        int opcaoEscolhida = sc.nextInt();
        sc.nextLine();
        return opcaoEscolhida;
    }

    public static void executarOpcao(Tv tv, int opcao) {
        switch (opcao) {
            case 1:
                tv.ligarDesligar();
                break;
            case 2:
                adicionarCanal(tv);
                break;
            case 3:
                removerCanal(tv);
                break;
            case 4:
                tv.proximoCanal();
                break;
            case 5:
                tv.canalAnterior();
                break;
            case 6:
                escolherCanal(tv);
                break;
            case 7:
                tv.aumentarVolume();
                break;
            case 8:
                tv.diminuirVolume();
                break;
            case 9:
                tv.imprimirCanais();
                break;
            case 10:
                tv.mostrarInformacoes();
                break;
            case 0:
                System.out.println("Encerrando o programa...");
                break;
            default:
                System.out.println("Opção inválida. Tente novamente.");
        }
    }


    public static void adicionarCanal(Tv tv) {
        System.out.print("Digite o número do canal: ");
        int numero = sc.nextInt();
        sc.nextLine();

        System.out.print("Digite o nome do canal: ");
        String nome = sc.nextLine();

        Canal novoCanal = new Canal(numero, nome);
        tv.adicionarCanal(novoCanal);

        System.out.println("Canal adicionado com sucesso.");
    }

    // Remove um canal da TV
    public static void removerCanal(Tv tv) {
        System.out.print("Digite o número do canal a remover: ");
        int numero = sc.nextInt();

        int indice = tv.encontrarCanal(numero);

        if (indice != -1) {
            Canal canalRemover = tv.getCanais().get(indice);
            tv.removerCanal(canalRemover);
            System.out.println("Canal removido com sucesso.");
        } else {
            System.out.println("Canal não encontrado.");
        }
    }

    // Escolhe um canal da lista
    public static void escolherCanal(Tv tv) {
        System.out.print("Digite o número do canal que deseja assistir: ");
        int numeroEscolhido = sc.nextInt();
        tv.escolherCanal(numeroEscolhido);
    }
}

