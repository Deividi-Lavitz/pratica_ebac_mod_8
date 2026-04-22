import java.util.Scanner;


public class Main {

    public static void imprimeCrescente(int num){
        for(int i = 0; i <= num; i++){
            System.out.println(i);
        }

    };

    public static void imprimeDecrescente(int num){
        for(int i = num; 0 <= i; i--){
            System.out.println(i);
        }

    };

    public static void imprimeNome(int num, String nome){
        boolean terminou = false;
        int cont = 0;

        do {
            System.out.println(nome);

            cont++;

            if(cont == num){
                terminou = true;
            }

        }while (!terminou);

    };


    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String input;
        String nome;
        int numero;

        System.out.println("Olá, digite seu nome: ");
        input = sc.nextLine().trim();

        nome = input;

        System.out.println("Agora digite um número positivo: ");
        input = sc.nextLine().trim();

        numero = Integer.parseInt(input);

        System.out.println("Ordem Crescente!");
        imprimeCrescente(numero);

        System.out.println("Ordem Decrescente!");
        imprimeDecrescente(numero);

        if(nome.length() > 6){
            imprimeNome(numero, nome);
        } else{
            System.out.println(nome);
        }

        sc.close();


    }
}
