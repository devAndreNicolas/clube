package clube.dao;

import clube.model.Associado;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class AssociadoDAO {

    private final MongoCollection<Document> collection;
    private final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;

    public AssociadoDAO() {
        MongoDatabase db = MongoConnection.getDatabase();
        collection = db.getCollection("associados");
    }

    // Mapper de Document para Associado
    private Associado documentToAssociado(Document doc) {
        Associado associado = new Associado();
        associado.setId(doc.getObjectId("_id").toHexString());
        associado.setNome(doc.getString("nome"));
        associado.setDataNascimento(LocalDate.parse(doc.getString("dataNascimento"), formatter));
        associado.setCpf(doc.getString("cpf"));
        associado.setRg(doc.getString("rg"));
        associado.setEndereco(doc.getString("endereco"));
        associado.setTelefone(doc.getString("telefone"));
        associado.setEmail(doc.getString("email"));
        return associado;
    }

    // Mapper de Associado para Document
    private Document associadoToDocument(Associado associado) {
        Document doc = new Document("nome", associado.getNome())
                .append("dataNascimento", associado.getDataNascimento().format(formatter))
                .append("cpf", associado.getCpf())
                .append("rg", associado.getRg())
                .append("endereco", associado.getEndereco())
                .append("telefone", associado.getTelefone())
                .append("email", associado.getEmail());
        if (associado.getId() != null) {
            doc.append("_id", new ObjectId(associado.getId()));
        }
        return doc;
    }

    public void inserir(Associado associado) {
        Document doc = associadoToDocument(associado);
        collection.insertOne(doc);
        associado.setId(doc.getObjectId("_id").toHexString());
    }

    public List<Associado> listarTodos() {
        List<Associado> associados = new ArrayList<>();
        for (Document doc : collection.find()) {
            associados.add(documentToAssociado(doc));
        }
        return associados;
    }

    public Associado buscarPorId(String id) {
        Document doc = collection.find(eq("_id", new ObjectId(id))).first();
        if (doc == null) return null;
        return documentToAssociado(doc);
    }

    public void atualizar(Associado associado) {
        Document doc = associadoToDocument(associado);
        collection.replaceOne(eq("_id", new ObjectId(associado.getId())), doc);
    }

    public void deletar(String id) {
        collection.deleteOne(eq("_id", new ObjectId(id)));
    }
}