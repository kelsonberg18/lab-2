package lab2;

/**
 * Classe que verifica os resumos se são iguais, e faz uma representação textual dos mesmos
 */
public class RegistroResumos {
    private Resumo[] resumos;
    private int quantidade;
    private int proxIndice;

    public RegistroResumos(int numeroDeResumos){
        this.resumos = new Resumo[numeroDeResumos];
        this.quantidade = 0;
        this.proxIndice = 0;

    }

    /**
     *
     * @param tema titulo ou possivel assunto, não sei qualquer um
     * @param conteudo texto com os detalhes
     */
    // metodo que checa se os temas são iguais usando metodo equals, e laço pra percorrer o array
    public void adiciona(String tema, String conteudo){
        for (int i = 0; i < this.quantidade; i++){
            if(this.resumos[i].getTema().equals(tema)){
                resumos[i] = new Resumo(conteudo, tema);
            }
        }
        // aqui atualiza o array, instanciando o mesmo, significa que é um tema novo
        this.resumos[this.proxIndice] = new Resumo(conteudo, tema);
        if(this.quantidade < this.resumos.length){
            this.quantidade++;
        }
        this.proxIndice++;
        if(this.proxIndice == this.resumos.length){
            this.proxIndice = 0;
        }
    }

    //aqui o array, onde cada posição contem uma frase juntando o tema e o conteudo
    public String[] pegaResumos(){
        String[] resultado = new String[this.quantidade];
        for (int i = 0; i < this.quantidade; i++){
            resultado[i] = this.resumos[i].getTema() + ": " + this.resumos[i].getConteudo();
        }
        return resultado;
    }
    //metodo que mostra os resumos de forma formatada, um abaixo do outro.
    public String imprimeResumos(){
        String saida = this.quantidade + " resumo (s) cadastrado (s)\n";
        for (int i = 0; i < this.quantidade; i++){
            //adiciona o tema atual
            saida += this.resumos[i].getTema();
            // checa se coloca a barra ou não
            if (i < this.quantidade - 1){
                saida += " | ";
            }
        }
        return saida;
    }
    // devolve o numero de resumos que temos guardados
    public int conta(){
        return this.quantidade;
    }
    //retrona true se o resumo existe, comparando o tema
    public boolean temResumo(String tema){
        for  (int i = 0; i < this.quantidade; i++){
            if(this.resumos[i].getTema().equals(tema)){
                return true;
            }
        }return false;
    }
    //procura a palavra-chave dentro do conteudo dos resumos ignora maiuscula e minuscula e retorna um array contendo apenas os temas.
    public String[] busca(String chaveDeBusca){
        int totalEncontrado = 0;
        for (int i = 0; i < this.quantidade; i++){
            if(this.resumos[i].getConteudo().toLowerCase().contains(chaveDeBusca.toLowerCase())){
                totalEncontrado++;
            }
        }
        String[] resultado = new String[totalEncontrado];
        int posicao = 0;
        for (int i = 0; i < this.quantidade; i++){
            if (this.resumos[i].getConteudo().toLowerCase().contains(chaveDeBusca.toLowerCase())){
                resultado[posicao] = this.resumos[i].getTema();
                posicao++;
            }
        }
        //ordem alfabetica exigido
        java.util.Arrays.sort(resultado);
        return resultado;
    }
}