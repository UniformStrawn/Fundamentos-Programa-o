
/**
 * Escreva uma descrição da classe BichosApp aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class AppBichosTeste
{
    public static void main(String args[]){ //o que for plural na classe bichos
        Bicho b1 = new Bicho("Fufu",2,"branca"); 
        Bicho b2 = new Bicho("Felix",3, "preto e branco");
        Bicho b3 = new Bicho("Ulisses",1,"amarelo"); 
        //eles guardam um endereço de memória / a referência a qual o objeto b1, b2 ou b3 se relaciona
        System.out.println(b1.toString()); 
        System.out.println(b2.toString()); 
        System.out.println(b3.toString());
        
        System.out.println("---Agora exercício 2 e 3---"); 
        //exercicio2
        Bicho[] vetor = new Bicho[5];  //antes de inserir objetos, o vetor mostra "null"
        System.out.println("Posição 0 antes de inserir : " + vetor[0]); 
        //exercicio3
        vetor[0] = b1; //agora o vetor guardou a REFERENCIA do objeto 
        vetor[1] = b2;
        vetor[2] = b3;
        System.out.println("Posição 0 depois de inserir : " + vetor[0]); //após inserir o objeto
        System.out.println("---Agora exercício 4---"); 
        //exercicio4
        CadastroBichos.mostraTodos(vetor); // para chamar o método mostraTodos 
        System.out.println("---Agora exercício 5---");
        //exercicio5
        int totalBichos = CadastroBichos.contaBichos(vetor); 
        System.out.println("O número de posições ocupadas é: " + totalBichos); 
        System.out.println("---Agora exercício 6---");
        //exercicio6
        boolean achouRex = CadastroBichos.procuraNome(vetor, "Rex");
        boolean achouFelix = CadastroBichos.procuraNome(vetor, "Felix");
        boolean achouUlisses = CadastroBichos.procuraNome(vetor, "Ulisses");
        System.out.println("O Rex está no vetor Bichos? " + achouRex); 
        System.out.println("O Felix está no vetor Bichos? " + achouFelix); 
        System.out.println("O Ulisses está no vetor Bichos? " + achouUlisses); 
        
        System.out.println("---Agora exercício 7---");
        CadastroBichos.novoNome(vetor,"Fufu", "Rufus"); 
        CadastroBichos.mostraTodos(vetor); 
        System.out.println("Objeto b1 original após a mudança: " +
        "\n" + b1.toString()); 
        
        System.out.println("---Agora exercício 8---");
        Bicho b4 = new Bicho("Arnaldo", 2, "marrom");
        CadastroBichos.adicionaBicho(vetor, b4); 
        CadastroBichos.mostraTodos(vetor); 
        System.out.println("O objeto [" + b4 + "] " + " foi adicionado"); 
        System.out.println("---Agora exercício 9---");
        CadastroBichos.removeNome(vetor, b2.getNome());
        CadastroBichos.mostraTodos(vetor); 
        System.out.println("O objeto [" + b2 + "] " + " foi removido"); 
        System.out.println("---Agora exercício 10---");
        CadastroBichos.mostraVazias(vetor); 
        System.out.println("---Agora exercício 11---");
        Bicho b5 = new Bicho("Bobby", 3, "verde");
        Bicho b6 = b5; 
        b6.setNome("Rutts");
        System.out.println(b5); 
        System.out.println("---Agora exercício 12---");
        Bicho b7 = new Bicho("Bart", 1, "azul");
        Bicho b8 = new Bicho("Bart", 1, "azul");
        System.out.println(b7==b8); //mesmo iguais, mostra falso, pois os ENDEREÇOS deles são diferentes, visto que os dois são somente new objects
        System.out.println("---Agora exercício 13---");
        
        Bicho b9 = new Bicho("Rex",2, "vermelho"); //váriavel b9 guarda uma seta que aponta pro Objeto "Rex"
        Bicho b10 = new Bicho("Lim",2, "amarelo"); //váriavel b10 guarda uma seta que aponta pro Objeto "Lim"
        Bicho[] vetor2 = new Bicho[3]; //váriavel aponta para um bloco de 3 espaços 
        
        vetor[0] = b9; // o espaço [0] do vetor de objetos ganha uma seta que aponta para o mesmo objeto de "Rex"
        vetor[1] = b10; 
        
        System.out.println("---Agora exercício 14---");
        Bicho b11 = new Bicho("Rex",3, "cachorro"); //um objeto foi criado 
        Bicho[] vetor3 = new Bicho[2]; //aqui criamos um vetor e não um objeto bicho em si, mas um objeto do tipo vetor
        vetor[0] = b11;//ambas as posições apontam pro mesmo objeto
        vetor[1] = b11;  
        //por apontarem para o mesmo, se mudar qualquer coisa em uma das posições a outra também sofrerá a mudança
        vetor[0].setNome("Pluto"); // vetor[1] tbm vai imprimir "Pluto", pois ambos referenciam o mesmo objeto 
        System.out.println("---Agora exercício 15---");
        
    }
}     