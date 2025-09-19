package clube.app;

import clube.model.Associado;
import clube.model.Dependente;
import clube.service.ClubeService;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        ClubeService service = new ClubeService();

        // Criar associado
        Associado associado = new Associado("Marcelinho Rocha", LocalDate.of(1980, 5, 20), "12345678900", "MG123456", "Rua A, 123", "31999999999", "joao@example.com");
        service.cadastrarAssociado(associado);
        System.out.println("Associado cadastrado com ID: " + associado.getId());

        // Criar dependente vinculado ao associado
        Dependente dependente = new Dependente(associado.getId(), "Cláudia da Silva", LocalDate.of(2010, 3, 15), "98765432100", "MG654321", "Rua A, 123", "31988888888", "maria@example.com");
        service.cadastrarDependente(dependente);
        System.out.println("Dependente cadastrado com ID: " + dependente.getId());

        // Listar associados
        System.out.println("Lista de associados:");
        service.listarAssociados().forEach(a -> System.out.println(a.getNome() + " - " + a.getCpf()));

        // Listar dependentes do associado
        System.out.println("Dependentes do associado " + associado.getNome() + ":");
        service.listarDependentesDoAssociado(associado.getId())
                .forEach(d -> System.out.println(d.getNome() + " - " + d.getCpf()));
    }
}