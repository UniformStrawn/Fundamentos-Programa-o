import java.util.Scanner;

/**
 * Escreva uma descrição da classe AppBichosDefinitio aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class AppBichos //"principal"
{   
    public static void main(String args[]){
        Scanner input = new Scanner(System.in); 
        String nome = ""; 
        int idade = 0;
        String cor = ""; 
        Bicho[] grupo = new Bicho[5]; 
        int opcao = 0;
        //
        do{
        System.out.println("===============MENU APPBICHOS=================");
        System.out.println("Bem vindo(a) ao AppBichos, selecione uma das opções abaixo: ");
        System.out.println("[1]. Adicionar um Bicho ao seu grupo");
        System.out.println("[2]. Mostrar seu grupo de Bichos");
        System.out.println("[3]. Número de Bichos ocupando seu grupo");
        System.out.println("[4]. Procurar o nome de um Bicho");
        System.out.println("[5]. Remover um Bicho do seu grupo");
        System.out.println("[6]. Sair do programa");
        System.out.println("==============================================");
        opcao = input.nextInt();
        input.nextLine(); 
        switch(opcao){
            case 1:
                System.out.println("Nome: ");
                nome = input.nextLine(); 
                System.out.println("Idade: ");
                idade = input.nextInt(); 
                input.nextLine(); 
                System.out.println("Cor: ");
                cor = input.nextLine(); 
                Bicho bnovo = new Bicho(nome, idade, cor); 
                if(CadastroBichos.adicionaBicho(grupo,bnovo)){ //recebe um vetor e um objeto 
                    System.out.println("Cadastro realizado!");
                }else{
                    System.out.println("O grupo está cheio");
                }
                break;
            case 2:
                 CadastroBichos.mostraTodos(grupo); 
                 break;
            case 3: 
                 System.out.println("["+CadastroBichos.contaBichos(grupo)+"]" + " estão ocupando seu grupo, limite = [5]"); 
                 break;
            case 4:
                 System.out.println("Insira o nome do bicho que deseja procurar: ");
                 nome = input.nextLine();
                 if(CadastroBichos.procuraNome(grupo,nome)){
                     System.out.println("Esse Bicho está presente no grupo!");
                 }else{
                     System.out.println("Esse Bicho não se encontra presente no grupo!");
                 }
                 break;
            case 5:
                 System.out.println("Insira nome do Bicho que deseja remover do grupo: ");
                 nome = input.nextLine();
                 CadastroBichos.removeNome(grupo,nome);
                 break;
            case 6:
                System.out.println("===============APP ENCERRADO=================");
                break;
            default:
                System.out.println("Opção inválida, escolha novamente"); 
                break;
        }
    }while(opcao !=6);
}
}