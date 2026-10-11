package lab2;

import java.util.Arrays;

/**
 * Classe que checa a as notas da disciplina, faz calculo de média, verifica se o aluno em questão foi aprovado
 * e na nova parte (evolução utiliza os pesos)
 *
 */
public class Disciplina {
    private String nome;
    private int horasEstudo;
    private double[] notas;
    private double media;
    private int[] pesos;

    /**
     *
     * @param nome da disciplina
     */
    // construtor onde inicializa os atributos o e array das 4 notas
    public Disciplina(String nome) {
        this.nome = nome;
        this.notas = new double[4];
        this.horasEstudo = 0;
        this.media = 0.0;
    }
    /**
     *
     * @param nome da disciplina
     * @param numeroNotas quantidade total de notas da disciplina
     */
    //novo construtor parte da evolução
    public Disciplina(String nome, int numeroNotas){
        this.nome = nome;
        this.notas = new double[numeroNotas];
        this.horasEstudo = 0;
        this.media = 0.0;
    }

    /**
     *
     * @param nome
     * @param numeroNotas
     * @param pesos pesos da disciplina
     */
    //novo construtor parte da evolução
    public Disciplina(String nome, int numeroNotas, int[] pesos){
        this.nome = nome;
        this.notas = new double[numeroNotas];
        this.pesos = pesos;
        this.horasEstudo = 0;
        this.media = 0.0;
    }

    /**
     *
     * @param horas parametro usado para cadastrar horas
     */
    //metodo usado no main para cadastrar horas
    public void cadastraHoras(int horas) {
        this.horasEstudo += horas;
    }

    /**
     *
     * @param nota posição da nota a ser cadastrado
     * @param valorNota valor numerico dessa nota
     */
    //metodo que atualiza a nota, no Array de notas, assumindo a posição 1 do array para 1ª nota e não posição 0.
    public void cadastraNota(int nota, double valorNota) {
        this.notas[nota - 1] = valorNota;
    }

    //metodo auxiliar para fazer o calculo da media, utilizando uma variavel 'soma' e o atributo media
    public double calculaMedia() {
        double soma = 0.0;
        //checa se os pesos não estão preenchidos //media aritmetica
        if (this.pesos == null){
            for (int i = 0; i < this.notas.length; i++){
                soma += this.notas[i];
            }
            this.media = soma / this.notas.length;

        //se os pesos existem media ponderada
        }else{
            int somaPesos = 0;
            for (int i = 0; i < this.notas.length; i++){
                soma  += this.notas[i] * this.pesos[i]; //multiplica nota pelo peso
                somaPesos += this.pesos[i]; //acumula a soma dos pesos
            }
            this.media = soma / somaPesos;
        }
        return this.media;
    }
    // checa se o metodo auxiliar funciona, se media >= 7 é aprovado
    public boolean aprovado() {
        calculaMedia();
        return this.media >= 7.0;
    }

    @Override
    public String toString() {
        return this.nome + " " + this.horasEstudo + " " + this.media + " " + Arrays.toString(notas);
    }
}