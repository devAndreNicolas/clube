package clube.service;

import clube.dao.AssociadoDAO;
import clube.dao.DependenteDAO;
import clube.model.Associado;
import clube.model.Dependente;

import java.util.List;

public class ClubeService {

    private final AssociadoDAO associadoDAO = new AssociadoDAO();
    private final DependenteDAO dependenteDAO = new DependenteDAO();

    // Associados
    public void cadastrarAssociado(Associado associado) {
        associadoDAO.inserir(associado);
    }

    public List<Associado> listarAssociados() {
        return associadoDAO.listarTodos();
    }

    public Associado buscarAssociado(String id) {
        return associadoDAO.buscarPorId(id);
    }

    public void atualizarAssociado(Associado associado) {
        associadoDAO.atualizar(associado);
    }

    public void deletarAssociado(String id) {
        dependenteDAO.listarPorAssociadoId(id).forEach(dep -> dependenteDAO.deletar(dep.getId())); // remove dependentes antes
        associadoDAO.deletar(id);
    }

    // Dependentes
    public void cadastrarDependente(Dependente dependente) {
        dependenteDAO.inserir(dependente);
    }

    public List<Dependente> listarDependentesDoAssociado(String associadoId) {
        return dependenteDAO.listarPorAssociadoId(associadoId);
    }

    public Dependente buscarDependente(String id) {
        return dependenteDAO.buscarPorId(id);
    }

    public void atualizarDependente(Dependente dependente) {
        dependenteDAO.atualizar(dependente);
    }

    public void deletarDependente(String id) {
        dependenteDAO.deletar(id);
    }
}