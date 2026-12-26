/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mikimup.api;

/**
 *
 * @author USER
 */
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import mikimup.model.Transaction;
import mikimup.model.TransactionDetail;

public class TransactionApiClient {

    private static final String BASE_URL = "http://localhost:8080/api/transactions";
    private final HttpClient client = HttpClient.newHttpClient();
    private final ObjectMapper mapper;

    public TransactionApiClient() {
        this.mapper = new ObjectMapper();
        this.mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
    }

    public List<Transaction> getAllTransactions() throws Exception {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .GET()
                .build();
        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        if (res.statusCode() >= 400) {
            throw new RuntimeException("HTTP " + res.statusCode() + ": " + res.body());
        }
        return mapper.readValue(res.body(), new TypeReference<List<Transaction>>() {
        });
    }

    public Transaction createTransaction(List<TransactionDetail> details) throws Exception {
        List<ItemRequest> items = new ArrayList<>();
        for (TransactionDetail d : details) {
            items.add(new ItemRequest(d.getIdProduct(), d.getJumlah()));
        }

        String json = mapper.writeValueAsString(new CreateTransactionRequest(items));

        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        if (res.statusCode() >= 400) {
            throw new RuntimeException("HTTP " + res.statusCode() + ": " + res.body());
        }
        return mapper.readValue(res.body(), Transaction.class);
    }

    public Transaction confirmPayment(int idTransaction) throws Exception {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/" + idTransaction + "/confirm-payment"))
                .method("PATCH", HttpRequest.BodyPublishers.noBody())
                .build();
        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        if (res.statusCode() >= 400) {
            throw new RuntimeException("HTTP " + res.statusCode() + ": " + res.body());
        }
        return mapper.readValue(res.body(), Transaction.class);
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CreateTransactionRequest {

        public List<ItemRequest> items;

        public CreateTransactionRequest() {
        }

        public CreateTransactionRequest(List<ItemRequest> items) {
            this.items = items;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ItemRequest {

        public int idProduct;
        public int jumlah;

        public ItemRequest() {
        }

        public ItemRequest(int idProduct, int jumlah) {
            this.idProduct = idProduct;
            this.jumlah = jumlah;
        }
    }
}
