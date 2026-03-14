package com.example.smarthomeassistant.gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainDashboard {

    public void showDashboard(Stage stage) {
        // Ana iskeletimiz
        BorderPane root = new BorderPane();

        // --- 1. SOL MENÜ (VBox: Elemanları dikey olarak alt alta dizer) ---
        VBox leftMenu = new VBox(20); // Elemanlar arası 20 piksel boşluk
        leftMenu.setPadding(new Insets(20)); // Kenarlardan 20 piksel iç boşluk
        leftMenu.setStyle("-fx-background-color: #2c3e50;"); // Koyu mavi-lacivert arkaplan
        leftMenu.setPrefWidth(200); // Menü genişliği
        leftMenu.setAlignment(Pos.TOP_CENTER); // İçindekileri üst-ortaya hizala

        // Menü Başlığı
        Label menuTitle = new Label("Smart Home");
        menuTitle.setStyle("-fx-text-fill: white; -fx-font-size: 22px; -fx-font-weight: bold;");

        // Menü Butonları
        Button btnDashboard = new Button("Dashboard");
        Button btnDevices = new Button("Devices");
        Button btnSettings = new Button("Settings");

        // Butonlara CSS ile aynı görünümü veriyoruz
        String btnStyle = "-fx-background-color: #34495e; -fx-text-fill: white; -fx-font-size: 14px; -fx-min-width: 150px; -fx-pref-height: 40px;";
        btnDashboard.setStyle(btnStyle);
        btnDevices.setStyle(btnStyle);
        btnSettings.setStyle(btnStyle);

        // Başlığı ve butonları sol menüye ekle
        leftMenu.getChildren().addAll(menuTitle, btnDashboard, btnDevices, btnSettings);


        // --- 2. ORTA İÇERİK ALANI ---
        // Şimdilik ortada sadece hoş geldin yazısı gösteren basit bir alan (StackPane) yapıyoruz
        StackPane centerContent = new StackPane();
        centerContent.setStyle("-fx-background-color: #ecf0f1;"); // Açık gri arkaplan

        Label welcomeLabel = new Label("Welcome to Smart Home Assistant!");
        welcomeLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: #2c3e50; -fx-font-weight: bold;");

        centerContent.getChildren().add(welcomeLabel);


        // --- 3. PARÇALARI BİRLEŞTİRME ---
        root.setLeft(leftMenu);     // Sol tarafa leftMenu'yü koy
        root.setCenter(centerContent); // Orta tarafa centerContent'i koy


        // Sahneyi oluştur ve göster (Genişliği 900 yaptık ki menü sığsın)
        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Smart Home Assistant - Dashboard");
        stage.setScene(scene);
        stage.show();
    }
}