import java.util.Scanner;
public class Main{
    public static void main(String[] args){

        System.out.println("===Cadastro de Pessoas===");

        int  quantidade = 0;
        System.out.println("Quantas pessoas deseja cadastrar: ");
        Scanner scanner = new Scanner(System.in);
        quantidade = scanner.nextInt();
        scanner.nextLine();

        String[]nome = new String[quantidade];
        int[] idade = new int[quantidade];


        int soma = 0;

        for (int i = 0; i < quantidade; i++){
            System.out.println("Nome: ");
            nome[i] = scanner.nextLine();

            System.out.println("Idade: ");
            idade[i] = scanner.nextInt();
            scanner.nextLine();
        }
        for (int s = 0; s < idade.length; s++){
            soma += idade[s];
        }
        int maior = idade[0] ;
        int indiceMaior = 0;
        for (int m = 0; m < idade.length; m ++){
            if (idade[m] > maior){
                maior = idade[m];
            }if(idade[m] > idade[indiceMaior]){
                indiceMaior = m;
            }

        } int media = soma / quantidade;


        System.out.println("==== Resultado ====");
        System.out.println("Total de pessoas: " + quantidade);
        System.out.println("Média das idades: " + media);
        System.out.println("Pessoa mais velha: " + nome[indiceMaior]);
        System.out.println("Idade: "+ idade[indiceMaior]);
}}