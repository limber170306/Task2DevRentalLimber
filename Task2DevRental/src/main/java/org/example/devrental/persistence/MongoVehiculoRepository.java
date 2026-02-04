package org.example.devrental.persistence;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.example.devrental.model.Vehiculo;
import org.example.devrental.repository.IVehiculoRepository;

public class MongoVehiculoRepository implements IVehiculoRepository {
    private final MongoCollection<Document> collection = ConexionMongo.getDatabase().getCollection("vehiculos");

    public void guardar(Vehiculo v) {
        Document doc = (new Document()).append("placa", v.getPlaca()).append("marca", v.getMarca()).append("modelo", v.getModelo()).append("precioDia", v.getPrecioDia());
        this.collection.insertOne(doc);
        System.out.println("MongoDB: Vehículo guardado -> " + String.valueOf(v));
    }
}
