package model;

import java.time.LocalDate;

public class Model {
    private String mataPelajaran;
    private String guru;
    private LocalDate tanggal;

    public Model(String mataPelajaran, String guru, LocalDate tanggal) {
        this.mataPelajaran = mataPelajaran;
        this.guru = guru;
        this.tanggal = tanggal;
    }

    // Getter dan Setter
    public String getMataPelajaran() { return mataPelajaran; }
    public void setMataPelajaran(String mataPelajaran) { this.mataPelajaran = mataPelajaran; }

    public String getGuru() { return guru; }
    public void setGuru(String guru) { this.guru = guru; }

    public LocalDate getTanggal() { return tanggal; }
    public void setTanggal(LocalDate tanggal) { this.tanggal = tanggal; }
}

