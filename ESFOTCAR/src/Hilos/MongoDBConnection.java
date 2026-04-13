package Hilos;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.MongoCollection;
import org.bson.Document;

public class MongoDBConnection {
    public static void guardar(Vehiculo v) {
        String url = "mongodb://esfotcar_user:Esfotcar123@ac-4f8yzuh-shard-00-00.9sfz61i.mongodb.net:27017,ac-4f8yzuh-shard-00-01.9sfz61i.mongodb.net:27017,ac-4f8yzuh-shard-00-02.9sfz61i.mongodb.net:27017/esfotcar?ssl=true&authSource=admin&appName=esfotcar";

        MongoClient mc = MongoClients.create(url);
        MongoDatabase database = mc.getDatabase("ESFOTCAR");
        MongoCollection<Document> collection = database.getCollection("esfotcar");
        Document d = new Document("código", v.getCodigo())
                .append("marca", v.getMarca())
                .append("modelo", v.getModelo())
                .append("precio", Double.valueOf(v.getPrecio()));
        collection.insertOne(d);
        mc.close();
    }
    public static boolean existeCodigo(String codigo) {

        String url = "mongodb://esfotcar_user:Esfotcar123@ac-4f8yzuh-shard-00-00.9sfz61i.mongodb.net:27017,ac-4f8yzuh-shard-00-01.9sfz61i.mongodb.net:27017,ac-4f8yzuh-shard-00-02.9sfz61i.mongodb.net:27017/esfotcar?ssl=true&authSource=admin&appName=esfotcar";

        MongoClient mc = MongoClients.create(url);
        MongoDatabase database = mc.getDatabase("ESFOTCAR");
        MongoCollection<Document> collection = database.getCollection("esfotcar");

        Document query = new Document("código", codigo);

        Document resultado = collection.find(query).first();

        mc.close();

        return resultado != null; // true si ya existe
    }

    public static String OUCodigo() {

        String url = "mongodb://esfotcar_user:Esfotcar123@ac-4f8yzuh-shard-00-00.9sfz61i.mongodb.net:27017,ac-4f8yzuh-shard-00-01.9sfz61i.mongodb.net:27017,ac-4f8yzuh-shard-00-02.9sfz61i.mongodb.net:27017/esfotcar?ssl=true&authSource=admin&appName=esfotcar";

        MongoClient mc = MongoClients.create(url);
        MongoDatabase database = mc.getDatabase("ESFOTCAR");
        MongoCollection<Document> collection = database.getCollection("esfotcar");

        Document doc = collection.find()
                .sort(new Document("_id", -1))
                .first();

        mc.close();

        if (doc != null) {
            return doc.getString("código");
        }

        return null;
    }


    public static String OSCodigo(String codigo) {

        if (codigo == null || codigo.isEmpty()) {
            return "C001";
        }

        int num = Integer.parseInt(codigo.substring(1));
        num++;

        return String.format("C%03d", num);
    }
}
