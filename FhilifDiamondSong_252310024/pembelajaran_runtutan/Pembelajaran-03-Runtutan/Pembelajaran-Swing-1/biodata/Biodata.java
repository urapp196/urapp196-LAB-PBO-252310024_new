package biodata;

public class Biodata {
    private String fullname;
    private int usia;
    private String alamat;

    // Method untuk menyimpan (setter)
    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public void setUsia(int usia) {
        this.usia = usia;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    // Method getter untuk mengambil value
    public String getFullname() {
        return fullname;
    }

    public int getUsia() {
        return usia;
    }

    public String getAlamat() {
        return alamat;
    }
}