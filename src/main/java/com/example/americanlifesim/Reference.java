package com.example.americanlifesim;

import javafx.animation.FadeTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Duration;

import java.util.ArrayList;
import java.util.Arrays;
import javafx.scene.layout.GridPane;

import static javafx.application.Application.launch;

public class Reference extends Application {

    private StringBuilder numInput = new StringBuilder();
    Button bt1, bt2, bt3, bt4, bt5, bt6;
    Button bt7, bt8, bt9, bt0;
    Button btClear, btEnter;
    ArrayList<Button> kys = new ArrayList<>();

    @Override
    public void start(Stage primaryStage) {

        BorderPane mainPane = new BorderPane();
        GridPane pain = new GridPane();


        bt1 = new Button("1");
        bt2 = new Button("2");
        bt3 = new Button("3");
        bt4 = new Button("4");
        bt5 = new Button("5");
        bt6 = new Button("6");
        bt7 = new Button("7");
        bt8 = new Button("8");
        bt9 = new Button("9");
        bt0 = new Button("0");
        btClear = new Button("X");
        btEnter = new Button("✓");

// Add to ArrayList in layout order
        kys.addAll(Arrays.asList(
                bt1, bt2, bt3,
                bt4, bt5, bt6,
                bt7, bt8, bt9,
                btClear, bt0, btEnter
        ));

        int counter = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 3; j++) {
                if (counter < kys.size()) {
                    pain.add(kys.get(counter), j, i);
                    counter++;
                }
            }
        }

        registerEventHandlers();
        VBox rightPane = new VBox(10, pain);
        mainPane.setRight(rightPane);

        Image image = new Image("https://imgs.search.brave.com/8MwoSXBkJAegSCpq3988ShKJJ50BqghdQRqBe9sWauw/rs:fit:500:0:1:0/g:ce/aHR0cHM6Ly90My5m/dGNkbi5uZXQvanBn/LzA5LzQzLzIzLzEw/LzM2MF9GXzk0MzIz/MTA0M19QaHpKWTRY/WlAxa0RuNzFOcFh6/b21LWVIydTNoRXB0/Ri5qcGc");
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(300);
        imageView.setFitHeight(300);
        mainPane.getChildren().add(imageView);


        Image image1 = new Image("https://imgs.search.brave.com/AhUrT6oioIRaSrLLS0auXJ45Naxc9v2sdpG7MjRPnvQ/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9tZWRp/YS5pc3RvY2twaG90/by5jb20vaWQvMTg0/MzM2MTkwL3Bob3Rv/L3dvb2Rlbi1kb3Vi/bGUtZG9vcnMuanBn/P3M9NjEyeDYxMiZ3/PTAmaz0yMCZjPVZI/OGk0Z0NsRm9hUWVL/OGxJM0tIeVM4Y21k/bzc5NzFNUlpJN3U1/QklKVlE9");
        ImageView imageView1 = new ImageView(image1);
        imageView1.setFitWidth(300);
        imageView1.setFitHeight(300);
        mainPane.getChildren().add(imageView1);


        btEnter.setOnAction(e -> {
            String entered = numInput.toString();
            passWord(entered, imageView, imageView1);
            numInput.setLength(0);
        });

        // create your scene (400 x 400 to clearly show KeyPadPane)
        Scene scene = new Scene(mainPane, 400, 300);

        primaryStage.setTitle("Enter Password (123)"); // Set the stage title
        primaryStage.setScene(scene); // Place the scene in the stage
        primaryStage.show(); // Display the stage
    }

    protected void registerEventHandlers() {
        for (Button button : kys) {
            String label = button.getText().trim();

            if (label.matches("\\d")) {
                button.setOnAction(e -> {
                    numInput.append(label);
                    System.out.println("-> " +  label);
                });
            } else if (label.equals("X")) {
                button.setOnAction(e -> {
                    numInput.setLength(0);
                    System.out.println("All clear boss.");
                });
            }
        }
    }

    private void passWord(String input, ImageView imageView, ImageView imageView1) {
        if (input.equals("123")) {
            System.out.println("Yo got that right.");

            FadeTransition open = new FadeTransition(Duration.millis(3000), imageView);
            open.setFromValue(0.0);
            open.setToValue(1.0);
            open.play();

            FadeTransition close = new FadeTransition(Duration.millis(3000), imageView1);
            close.setFromValue(1.0);
            close.setToValue(0.0);
            close.play();
        } else {
            System.out.println("Awww, did someone forget their password?");
        }
    }



    public static void main(String[] args) {
        launch(args);
    }




}
