
/**
 * Escreva uma descrição da classe CadastraBicho2 aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
public class CadastroBichos //tudo que remete mecher no vetor ("coletivo") é aqui
{
    /**
     * Como o  método main é static, ele roda de forma independente, direto e somente na classe Principal.
     * Se tentar chamar o método mostraTodos(vetor) dentro do main, o Java exige que o mostraTodos
     * também seja static.
     * 
     * a palavra void significa "vazio" ou "nada" em Java. Ela avisa ao compilador que o 
     * método vai realizar uma tarefa, mas não vai devolver nenhum dado de volta para quem o chamou.
     * Só vai receber o vetor, percorrer as posições e cuspir o texto pra tela, não vai calcular nada
     */    
    public static void mostraTodos(Bicho[] vetor){
        for(int i = 0; i<vetor.length; i++){
            if(vetor[i] != null){
                 System.out.println("A posição[" + i + "] têm: " + 
                 "\n" + vetor[i]);
            }
        }
    }
    //ele pede para que retorne um numero ( de posições ocupadas), logo, não é void
    public static int contaBichos(Bicho[] vetor){
        int contador = 0; 
        for(int i =0; i< vetor.length;i++){
          if(vetor[i] != null){
                 contador++;
          }
        }
        return contador; 
    }
    //se a String nome for igual ao getNome(nome do objeto), ele retorna true, e como quer retornar algo, não é void, é um boolean
    public static boolean procuraNome(Bicho[] vetor, String nome){
       for(int i = 0; i<vetor.length; i++){
        if(vetor[i] != null){// se tiver algo na posicao, prossiga
            if(vetor[i].getNome().equalsIgnoreCase(nome)){
            return true; 
          }
        }
       }
       return false; //se o laço for viu tudo e não deu TRUE para nada, então será falso o retorno
    }
    //como n é pra retornar nada, é void
    public static void novoNome(Bicho[] vetor, String nomeAntigo, String nomeNovo){
        for(int i =0; i<vetor.length; i++){
            if(vetor[i] != null){
                if(vetor[i].getNome().equalsIgnoreCase(nomeAntigo)){ //pq estamos comparando Strings 
                    vetor[i].setNome(nomeNovo);
                    System.out.println("Nome alterado de " + nomeAntigo + " para " + nomeNovo); 
                    return; 
                }
            }
        }
        //se não achar o nome antigo 
        System.out.println("Bicho com o nome: " + nomeAntigo + " não foi encontrado"); 
        //return pode ser usada de duas formas:
        //como um valor (para não voids) 
        //sozinho (para voids) -> funciona como um break; 
    }
    //recebe um vetor e um objeto e adiciona esse objeto ao vetor 
    public static boolean adicionaBicho(Bicho[] vetor, Bicho novoObjeto){
        for(int i =0; i<vetor.length;i++){
            if(vetor[i] == null){ //o primeiro espaço em branco ele adiciona
                vetor[i] = novoObjeto; 
                return true;//para o código para n trocar mais nada
            }
        }
        return false; 
    }
    //remove um objeto
    public static void removeNome(Bicho[] vetor, String nomeRemover){
        for(int i =0; i<vetor.length;i++){
            if(vetor[i] != null){ 
                if(vetor[i].getNome().equalsIgnoreCase(nomeRemover)){
                vetor[i] = null;  //tu apaga a referência do objeto
                System.out.println("O Bicho [" + nomeRemover + "] foi removido do grupo"); 
                return; //para o código para n trocar mais nada
                }
            }
        }
        System.out.println("Objeto que se deseja remover não existe");
    }
    public static void mostraVazias(Bicho[] vetor){
        for(int i = 0; i<vetor.length; i++){
            if(vetor[i] == null){
                 System.out.println("A posição [" + i + "] está vazia"); 
            }
        }
    }
    
    }
