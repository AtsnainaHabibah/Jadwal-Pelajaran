package com.mycompany.jadwalpelajaran; // Paket Anda sudah benar

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // --- INI BAGIAN YANG DIPERBAIKI ---
            // Kita harus menggunakan path absolut dari root classpath (src/main/java)
            // Tanda "/" di awal berarti "mulai dari root"
            // Path-nya menjadi: /<nama_paket_view>/<nama_file.fxml>
            
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/HomePageView.fxml"));
            
            // ------------------------------------

            Parent root = loader.load();
            Scene scene = new Scene(root);
            
            primaryStage.setTitle("Aplikasi Jadwal Pelajaran");
            primaryStage.setScene(scene);
            primaryStage.show();
            
        } 

        catch (IOException e) {
            e.printStackTrace();
            System.err.println("Gagal memuat FXML!");
            // Ubah pesan ini agar menunjuk ke 'src/main/resources'
            System.err.println("Pastikan file 'HomePageView.fxml' ada di 'src/main/resources/view/'"); 

        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}