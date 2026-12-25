package mikimup.model;

/**
 *
 * @author USER
 */
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonAlias;

@JsonIgnoreProperties(ignoreUnknown = true)

public class Product {

    @JsonAlias({"id", "idProduct", "id_product"})
    private int idProduct;

    @JsonAlias({"name", "namaProduct", "nama_product"})
    private String namaProduct;

    @JsonAlias({"price", "harga"})
    double harga;

    @JsonAlias({"kategori", "category"})
    private String kategori;

    public Product() {
    }

    //Construct Product READ
    public Product(int idProduct, String namaProduct, double harga, String kategori) {
        this.idProduct = idProduct;
        this.namaProduct = namaProduct;
        this.harga = harga;
        this.kategori = kategori;
    }

    //Get dan setter
    public int getIdProduct() {
        return idProduct;
    }

    public String getNamaProduct() {
        return namaProduct;
    }

    public double getHarga() {
        return harga;
    }

    public String getKategori() {
        return kategori;
    }

    public void setIdProduct(int idProduct) {
        this.idProduct = idProduct;
    }

    public void setNamaProduct(String namaProduct) {
        this.namaProduct = namaProduct;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }
}
