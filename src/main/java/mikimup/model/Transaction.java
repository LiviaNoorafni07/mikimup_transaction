package mikimup.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Transaction {

    private int idTransaction;
    private Date tanggal;

    @JsonAlias({"totalHarga", "totalharga"})
    private double totalharga;

    private String status;
    private List<TransactionDetail> details = new ArrayList<>();

    public Transaction() {
    }

    public Transaction(int idTransaction, Date tanggal, double totalharga, String status) {
        this.idTransaction = idTransaction;
        this.tanggal = tanggal;
        this.totalharga = totalharga;
        this.status = status;
    }

    public Transaction(double totalharga, String status) {
        this.totalharga = totalharga;
        this.status = status;
    }

    public int getIdTransaction() {
        return idTransaction;
    }

    public Date getTanggal() {
        return tanggal;
    }

    public double getTotalharga() {
        return totalharga;
    }

    public String getStatus() {
        return status;
    }

    public void setTanggal(Date tanggal) {
        this.tanggal = tanggal;
    }

    public void setIdTransaction(int idTransaction) {
        this.idTransaction = idTransaction;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<TransactionDetail> getDetails() {
        return details;
    }

    public void setDetails(List<TransactionDetail> details) {
        this.details = details == null ? new ArrayList<>() : details;
    }

    public void addDetail(TransactionDetail detail) {
        this.details.add(detail);
    }

    public void setTotalharga(double totalharga) {
        this.totalharga = totalharga;
    }
}
