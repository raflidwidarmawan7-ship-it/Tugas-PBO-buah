package com.mycompany.smartfruitstore;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SmartFruitStore extends Application {

    private TokoBuah tokoBuah;
    private Stage primaryStage;
    private Scene sceneLogin;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;

        tokoBuah = new TokoBuah("Smart Fruit Store");
        tokoBuah.bukaToko();
        tokoBuah.muatDataDariFile();

        sceneLogin = buatSceneLogin();

        primaryStage.setTitle("Smart Fruit Store - Login Kasir");
        primaryStage.setScene(sceneLogin);
        primaryStage.setResizable(false);
        primaryStage.setMinWidth(420);
        primaryStage.setMinHeight(330);
        primaryStage.centerOnScreen();

        primaryStage.setOnCloseRequest(event -> {
            boolean keluar = DialogHelper.tampilkanKonfirmasi(
                    "Konfirmasi Keluar", "Tutup Aplikasi Smart Fruit Store",
                    "Data akan disimpan otomatis sebelum aplikasi ditutup. Keluar sekarang?");
            if (keluar) {
                tokoBuah.simpanDataKeFile();
            } else {
                event.consume();
            }
        });

        primaryStage.show();
    }

    private Scene buatSceneLogin() {
        VBox rootLogin = new VBox(12);
        rootLogin.setPadding(new Insets(25));
        rootLogin.setAlignment(Pos.CENTER);
        rootLogin.setStyle("-fx-background-color: #f4f9f4;");

        Label lblJudul = new Label("SMART FRUIT STORE");
        lblJudul.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #15803d;");
        Label lblSubjudul = new Label("Login Kasir (admin / 1234)");
        lblSubjudul.setStyle("-fx-font-size: 12px; -fx-text-fill: #555555;");

        GridPane gridForm = new GridPane();
        gridForm.setHgap(10);
        gridForm.setVgap(6);
        gridForm.setAlignment(Pos.CENTER);

        TextField tfUsername = new TextField();
        tfUsername.setPromptText("Masukkan username...");
        tfUsername.setPrefWidth(210);
        Label lblErrUser = new Label("");
        lblErrUser.setStyle("-fx-text-fill: #dc2626; -fx-font-size: 11px;");

        PasswordField pfPassword = new PasswordField();
        pfPassword.setPromptText("Masukkan password...");
        pfPassword.setPrefWidth(210);
        Label lblErrPass = new Label("");
        lblErrPass.setStyle("-fx-text-fill: #dc2626; -fx-font-size: 11px;");

        gridForm.add(new Label("Username:"), 0, 0);
        gridForm.add(tfUsername, 1, 0);
        gridForm.add(lblErrUser, 1, 1);
        gridForm.add(new Label("Password:"), 0, 2);
        gridForm.add(pfPassword, 1, 2);
        gridForm.add(lblErrPass, 1, 3);

        Button btnLogin = new Button("Masuk");
        btnLogin.setStyle("-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold;");
        btnLogin.setPrefWidth(100);

        Button btnReset = new Button("Reset");
        btnReset.setStyle("-fx-background-color: #e2e8f0; -fx-text-fill: #1e293b;");
        btnReset.setPrefWidth(100);

        HBox boxTombol = new HBox(10, btnLogin, btnReset);
        boxTombol.setAlignment(Pos.CENTER);

        Label lblHint = new Label("Tekan Enter untuk login | ESC untuk reset form");
        lblHint.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b;");

        rootLogin.getChildren().addAll(lblJudul, lblSubjudul, gridForm, boxTombol, lblHint);
        Scene scene = new Scene(rootLogin, 420, 330);

        Runnable aksiLogin = () -> {
            tfUsername.setStyle("");
            lblErrUser.setText("");
            pfPassword.setStyle("");
            lblErrPass.setText("");

            String user = tfUsername.getText().trim();
            String pass = pfPassword.getText();
            boolean valid = true;

            if (user.isEmpty()) {
                tfUsername.setStyle("-fx-border-color: #dc2626;");
                lblErrUser.setText("Username wajib diisi.");
                valid = false;
            }
            if (pass.isEmpty()) {
                pfPassword.setStyle("-fx-border-color: #dc2626;");
                lblErrPass.setText("Password wajib diisi.");
                valid = false;
            } else if (pass.length() < 4) {
                pfPassword.setStyle("-fx-border-color: #dc2626;");
                lblErrPass.setText("Password minimal 4 karakter.");
                valid = false;
            }

            if (!valid) {
                return;
            }

            if (user.equalsIgnoreCase("admin") && pass.equals("1234")) {
                bukaDashboardFXML(user);
                tfUsername.clear();
                pfPassword.clear();
            } else {
                DialogHelper.tampilkanAlert(AlertType.ERROR, "Login Gagal",
                        "Kredensial Tidak Cocok",
                        "Username atau password salah. Gunakan 'admin' dan '1234'.");
            }
        };

        btnLogin.setOnAction(event -> aksiLogin.run());
        pfPassword.setOnAction(event -> aksiLogin.run());
        btnReset.setOnAction(event -> {
            tfUsername.clear();
            pfPassword.clear();
            tfUsername.setStyle("");
            lblErrUser.setText("");
            pfPassword.setStyle("");
            lblErrPass.setText("");
        });

        btnLogin.setOnMouseEntered(e
                -> btnLogin.setStyle("-fx-background-color: #15803d; -fx-text-fill: white; -fx-font-weight: bold;"));
        btnLogin.setOnMouseExited(e
                -> btnLogin.setStyle("-fx-background-color: #16a34a; -fx-text-fill: white; -fx-font-weight: bold;"));

        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {
                btnReset.fire();
            }
        });

        return scene;
    }

    private void bukaDashboardFXML(String namaKasir) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("DashboardView.fxml"));
            Parent rootDashboard = loader.load();

            DashboardController controller = loader.getController();
            controller.initData(tokoBuah, namaKasir, () -> {
                primaryStage.setTitle("Smart Fruit Store - Login Kasir");
                primaryStage.setScene(sceneLogin);
                primaryStage.setResizable(false);
                primaryStage.setWidth(420);
                primaryStage.setHeight(330);
                primaryStage.centerOnScreen();
            });

            Scene sceneDashboard = new Scene(rootDashboard, 960, 660);

            sceneDashboard.getAccelerators().put(
                    new KeyCodeCombination(KeyCode.S, KeyCombination.CONTROL_DOWN),
                    controller::handleSimpanData
            );

            primaryStage.setTitle("Smart Fruit Store - Dashboard Utama");
            primaryStage.setScene(sceneDashboard);
            primaryStage.setResizable(true);
            primaryStage.setMinWidth(900);
            primaryStage.setMinHeight(620);
            primaryStage.centerOnScreen();

        } catch (IOException | NullPointerException e) {
            DialogHelper.tampilkanAlert(AlertType.ERROR, "Gagal Memuat FXML",
                    "DashboardView.fxml Tidak Dapat Dibuka",
                    "Pastikan DashboardView.fxml berada di src/main/resources/com/mycompany/smartfruitstore/.\nDetail: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
