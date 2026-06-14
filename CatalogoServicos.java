import java.util.ArrayList;

public class CatalogoServicos {
    private ArrayList<Servico> servicos;

    public CatalogoServicos() {
        servicos = new ArrayList<>();

        cadastrarServico("Criação de Logo", "Criação de identidade visual para empresas.", 150.00);
        cadastrarServico("Desenvolvimento de Site", "Criação de site profissional.", 2500.00);
        cadastrarServico("Consultoria em TI", "Consultoria para soluções tecnológicas.", 400.00);
    }

    public boolean cadastrarServico(String nome, String descricao, double valor) {
        if (nome == null || nome.trim().isEmpty()) {
            System.out.println("Erro: o nome do serviço não pode ser vazio.");
            return false;
        }

        if (valor < 0) {
            System.out.println("Erro: o valor do serviço não pode ser negativo.");
            return false;
        }

        Servico novoServico = new Servico(nome, descricao, valor);
        servicos.add(novoServico);

        System.out.println("Serviço cadastrado com sucesso!");
        return true;
    }

    public void listarServicos() {
        if (servicos.isEmpty()) {
            System.out.println("Nenhum serviço cadastrado.");
            return;
        }

        System.out.println("\nSERVIÇOS CADASTRADOS:");

        for (Servico servico : servicos) {
            servico.exibirInformacoes();
        }
    }

    public Servico buscarServicoPorNome(String nome) {
        for (Servico servico : servicos) {
            if (servico.getNome().equalsIgnoreCase(nome)) {
                return servico;
            }
        }

        return null;
    }
}