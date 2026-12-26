package mikimup.controller;

import java.util.Collections;
import java.util.List;
import mikimup.api.TransactionApiClient;
import mikimup.model.PaymentStrategy;
import mikimup.model.Transaction;
import mikimup.model.TransactionDetail;

public class TransaksiController {

    private final TransactionApiClient apiClient;

    public TransaksiController() {
        this.apiClient = new TransactionApiClient();
    }

    public TransaksiController(TransactionApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public List<Transaction> getAllTransactions() {
        try {
            return apiClient.getAllTransactions();
        } catch (Exception e) {
            System.out.println("Error ambil transaksi: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public List<TransactionDetail> getDetailByTransactionId(int idTransaction) {
        for (Transaction tx : getAllTransactions()) {
            if (tx.getIdTransaction() == idTransaction) {
                return tx.getDetails();
            }
        }
        return Collections.emptyList();
    }

    public boolean simpanTransaksi(Transaction transaction) {
        try {
            Transaction created = apiClient.createTransaction(transaction.getDetails());
            transaction.setIdTransaction(created.getIdTransaction());
            transaction.setStatus(created.getStatus());
            transaction.setTotalharga(created.getTotalharga());
            return true;
        } catch (Exception e) {
            System.out.println("Error simpan transaksi: " + e.getMessage());
            return false;
        }
    }

    public String prosesTransaksi(Transaction transaction, double jumlahBayar, PaymentStrategy strategy) {
        if (transaction.getDetails() == null || transaction.getDetails().isEmpty()) {
            return "Keranjang belanjaan masih kosong!";
        }

        if (!strategy.proses(transaction.getTotalharga(), jumlahBayar)) {
            return strategy.getPesan();
        }

        try {
            Transaction created = apiClient.createTransaction(transaction.getDetails());
            Transaction confirmed = apiClient.confirmPayment(created.getIdTransaction());

            transaction.setIdTransaction(confirmed.getIdTransaction());
            transaction.setStatus(confirmed.getStatus());
            transaction.setTotalharga(confirmed.getTotalharga());
            transaction.setDetails(confirmed.getDetails());

            return "SUCCESS:" + strategy.getPesan();
        } catch (Exception e) {
            return "Gagal memproses transaksi ke server: " + e.getMessage();
        }
    }
}
