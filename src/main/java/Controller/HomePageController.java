package Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.Model;
import java.time.LocalDate;

public class HomePageController {

    @FXML private TextField txtPelajaran;
    @FXML private TextField txtGuru;
    @FXML private DatePicker datePelajaran;
    @FXML private TableView<Model> tableJadwal;
    @FXML private TableColumn<Model, String> colPelajaran;
    @FXML private TableColumn<Model, String> colGuru;
    @FXML private TableColumn<Model, LocalDate> colTanggal;

    private final ObservableList<Model> daftarJadwal = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        // set data kolom table
        colPelajaran.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getMataPelajaran()));
        colGuru.setCellValueFactory(cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().getGuru()));
        colTanggal.setCellValueFactory(cell -> new javafx.beans.property.SimpleObjectProperty<>(cell.getValue().getTanggal()));

        // isi tabel dengan list
        tableJadwal.setItems(daftarJadwal);

        // klik data di tabel => muncul ke textfield
        tableJadwal.setOnMouseClicked(e -> {
            Model selected = tableJadwal.getSelectionModel().getSelectedItem();
            if (selected != null) {
                txtPelajaran.setText(selected.getMataPelajaran());
                txtGuru.setText(selected.getGuru());
                datePelajaran.setValue(selected.getTanggal());
            }
        });
    }

    @FXML
    private void tambahJadwal() {
        if (txtPelajaran.getText().isEmpty() || txtGuru.getText().isEmpty() || datePelajaran.getValue() == null) {
            alert("Harap isi semua kolom!");
            return;
        }

        daftarJadwal.add(new Model(txtPelajaran.getText(), txtGuru.getText(), datePelajaran.getValue()));
        clearInput();
    }

    @FXML
    private void ubahJadwal() {
        Model selected = tableJadwal.getSelectionModel().getSelectedItem();
        if (selected == null) {
            alert("Pilih data yang mau diubah!");
            return;
        }

        selected.setMataPelajaran(txtPelajaran.getText());
        selected.setGuru(txtGuru.getText());
        selected.setTanggal(datePelajaran.getValue());
        tableJadwal.refresh();
        clearInput();
    }

    @FXML
    private void hapusJadwal() {
        Model selected = tableJadwal.getSelectionModel().getSelectedItem();
        if (selected != null) {
            daftarJadwal.remove(selected);
            clearInput();
        } else {
            alert("Pilih data yang mau dihapus!");
        }
    }

    private void clearInput() {
        txtPelajaran.clear();
        txtGuru.clear();
        datePelajaran.setValue(null);
    }

    private void alert(String pesan) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Informasi");
        alert.setHeaderText(null);
        alert.setContentText(pesan);
        alert.showAndWait();
    }
}

