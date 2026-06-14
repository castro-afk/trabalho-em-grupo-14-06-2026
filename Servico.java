public class Servico {
    private String nome;
    private String descricao;
    private double valor;

    public Servico(String nome, String descricao, double valor) {
        this.nome = nome;
        this.descricao = descricao;
        this.valor = valor;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getValor() {
        return valor;
    }

    public void exibirInformacoes() {
        System.out.println("----------------------------");
        System.out.println("Nome: " + nome);
        System.out.println("Descrição: " + descricao);
        System.out.printf("Valor: R$ %.2f%n", valor);
        System.out.println("----------------------------");
    }
}