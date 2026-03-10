import com.mongodb.client.*;
import org.bson.Document;

public class mongo {
    public static void main(String[] args) {

        // MongoDB local
        String uri = "mongodb+srv://faizatha2217_ATLAS@products.erv7x.mongodb.net/?appName=mongosh+2.5.9";

        MongoClient client = MongoClients.create(uri);

        MongoDatabase db = client.getDatabase("shopAtlas");
        MongoCollection<Document> users = db.getCollection("products");

        // Fetch all data
        FindIterable<Document> result = users.find();

        for (Document doc : result) {
            System.out.println(doc.toJson());
        }

        client.close();
    }
}
