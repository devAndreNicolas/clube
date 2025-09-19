package clube.dao;

import clube.model.Dependente;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class DependenteDAO {

    private final MongoCollection<Document> collection;
    private final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;

    public DependenteDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        collection = db.getCollection("dependentes");
    }

    private Dependente documentToDependente(Document doc) {
        Dependente d = new Dependente();
        d.setId(doc.getObjectId("_id").toHexString());
        d.setAssociadoId(doc.getString("associadoId"));
        d.setNome(doc.getString("nome"));
        d.setDataNascimento(LocalDate.parse(doc.getString("dataNascimento"), formatter));
        d.setCpf(doc.getString("cpf"));
        d.setRg(doc.getString("rg"));
        d.setEndereco(doc.getString("endereco"));
        d.setTelefone(doc.getString("telefone"));
        d.setEmail(doc.getString("email"));
        return d;
    }

    private Document dependenteToDocument(Dependente d) {
        Document doc = new Document("associadoId", d.getAssociadoId())
                .append("nome", d.getNome())
                .append("dataNascimento", d.getDataNascimento().format(formatter))
                .append("cpf", d.getCpf())
                .append("rg", d.getRg())
                .append("endereco", d.getEndereco())
                .append("telefone", d.getTelefone())
                .append("email", d.getEmail());
        if (d.getId() != null) {
            doc.append("_id", new ObjectId(d.getId()));
        }
        return doc;
    }

    public void inserir(Dependente dependente) {
        Document doc = dependenteToDocument(dependente);
        collection.insertOne(doc);
        dependente.setId(doc.getObjectId("_id").toHexString());
    }

    public List<Dependente> listarPorAssociadoId(String associadoId) {
        List<Dependente> dependentes = new ArrayList<>();
        for (Document doc : collection.find(eq("associadoId", associadoId))) {
            dependentes.add(documentToDependente(doc));
        }
        return dependentes;
    }

    public Dependente buscarPorId(String id) {
        Document doc = collection.find(eq("_id", new ObjectId(id))).first();
        if (doc == null) return null;
        return documentToDependente(doc);
    }

    public void atualizar(Dependente dependente) {
        Document doc = dependenteToDocument(dependente);
        collection.replaceOne(eq("_id", new ObjectId(dependente.getId())), doc);
    }

    public void deletar(String id) {
        collection.deleteOne(eq("_id", new ObjectId(id)));
    }
}