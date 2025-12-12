package com.example.americanlifesim;
// GitHub link https://github.com/Hushpuppery/AmericanLifeSimOG
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Brains extends Application {

    private Person player;

    private Tree paths;
    private Branches currentPath;

    private Button[] choices = new Button[4];
    private TextArea consequences = new TextArea();
    private ImageView gameImage = new ImageView();

    private Label ageLabel = new Label("Age: " );
    private Label wealthLabel = new Label("Wealth: ");
    private Label happinessLabel = new Label("Happiness: ");
    private Label familyLabel = new Label("Family: ");


    @Override
    public void start(Stage primaryStage) throws Exception {

        //Default player stats
        player = new Person(0, 0, 0, 0);
        updatePersonUI();


        // * Title Screen setup
        BorderPane titleStart = new BorderPane();

        titleStart.setStyle("-fx-background-color: grey;");

        // start button
        Button start = new Button("Start New Game");
        start.setStyle("");

        titleStart.setCenter(start);
        titleStart.setTop(TitleScreen());



        // Title Scene setup
        Scene title = new Scene(titleStart, 550, 550);
        primaryStage.setTitle("Welcome to Life!");
        primaryStage.setScene(title);
        primaryStage.setResizable(false);
        primaryStage.show();



        // * Game UI setup

        BorderPane gameUI = new BorderPane();
        gameUI.setStyle("-fx-background-color: grey;");


        // player stats UI setup

        VBox playerUI = new VBox(50, wealthLabel, happinessLabel, familyLabel, ageLabel);
        playerUI.setPadding(new Insets(15, 15, 15, 15));


        // gameUI placement

        gameUI.setTop(makeConsequences());
        gameUI.setLeft(makeChoices());
        gameUI.setRight(playerUI);


        paths = new Tree();
        currentPath = paths.getBeginning();
        consequences.setText(currentPath.getGameText());
        updateChoices();


        // Game scene setup
        Scene inGame = new Scene(gameUI, 700, 700);



        // * Code for starting new Game
        start.setOnAction( e -> {
            primaryStage.setScene(inGame);
        });

    }

    // Title Screen Title
    private HBox TitleScreen() {
        HBox america = new HBox(40);
        america.setPadding(new Insets(15, 15, 15, 15));

        Label titleName = new Label("American Life Simulator");

        titleName.setFont(Font.font("Comic Sans MS", 20));
        titleName.setStyle("-fx-text-fill: White;");


        ImageView titleImage = new ImageView(new javafx.scene.image.Image(getClass().getResource("/Images/gettyimages-American Flag.jpg").toExternalForm()));
        titleImage.setFitWidth(220);
        titleImage.setFitHeight(200);

        america.getChildren().addAll(titleName, titleImage);
        return america;
    }

    // In game UI creation
    private HBox makeConsequences() {
        HBox gameConsequence = new HBox(25);
        gameConsequence.setPadding(new Insets(15, 15, 15, 15));

        // Consequences text area setup
        consequences.setEditable(false);
        consequences.setWrapText(true);
        consequences.setFont(Font.font("Times New Roman", 15));


        gameImage.setFitHeight(300);
        gameImage.setFitWidth(350);

        gameConsequence.getChildren().addAll(consequences, gameImage);
        return gameConsequence;
    }

    private VBox makeChoices() {
        VBox gameChoice = new VBox(30);
        gameChoice.setPadding(new Insets(15, 5, 5, 5));

        for (int i = 0; i < 4; i++) {
            choices[i] = new Button();
        }

        // sets alignments for choice buttons
        for (Button choice: choices) {
            VBox.setMargin(choice, new Insets(0, 0, 0, 15));
            gameChoice.getChildren().add(choice);
        }

        return gameChoice;
    }

    private void updateChoices() {
        String[] choiceOptions = currentPath.getChoiceOptions();
        for (int i = 0; i < choices.length; i++) {
            if (i < choiceOptions.length) {
                choices[i].setText(choiceOptions[i]);
                choices[i].setVisible(true);

                int index = i;
                choices[i].setOnAction(e -> {
                    // Move to next branch
                    currentPath = currentPath.getNextBranch(index);

                    if (currentPath == null) {
                        currentPath = paths.getRetirementEnding(player);
                        consequences.setText(currentPath.getGameText());
                        updatePersonUI();
                        for (Button choice : choices) choice.setVisible(false);
                        return;
                    }

                    if (currentPath.getGameText().contains("Get a Job")) {
                        currentPath = paths.randomJobSelector();
                    } else if (currentPath.getGameText().contains("Live and Learn")) {
                        currentPath = paths.randomCollegeJobSelector();
                    } else if (currentPath.getGameText().contains("Continue")) {
                        currentPath = paths.randomEventSelector();
                    }

                    // Update UI
                    consequences.setText(currentPath.getGameText());
                    currentPath.updatePlayer(player);
                    updatePersonUI();

                    // Retirement check at age 60
                    if (player.getAge() >= 60) {
                        currentPath = paths.getRetirementEnding(player);
                        consequences.setText(currentPath.getGameText());
                        updatePersonUI();
                        for (Button choice : choices) choice.setVisible(false);
                        return;
                    }

                    // Marriage  at 35
                    if (player.getAge() >= 35 && !player.isMarriage()) {
                        currentPath = paths.getMarryEvent();
                        consequences.setText(currentPath.getGameText());
                        currentPath.updatePlayer(player);
                        updatePersonUI();

                        player.setMarriage(true); // flag so it only happens once
                        updateChoices();
                        return;
                    }

                    updateChoices();
                });
            } else {
                choices[i].setVisible(false);
            }
        }

        // Update image
        ImageView[] image = currentPath.getBranchImage();
        if (image.length > 0) {
            gameImage.setImage(image[0].getImage());
        }
    }


    private void updatePersonUI() {
        wealthLabel.setText("Wealth: " + player.getWealth());
        happinessLabel.setText("Happiness: " + player.getHappiness());
        familyLabel.setText("Family: " + player.getFamily());
        ageLabel.setText("Age: " + player.getAge());

        Font statsFont = Font.font("Times New Roman", 18); // bigger font size
        ageLabel.setFont(statsFont);
        wealthLabel.setFont(statsFont);
        happinessLabel.setFont(statsFont);
        familyLabel.setFont(statsFont);

        ageLabel.setStyle("-fx-text-fill: white;");
        wealthLabel.setStyle("-fx-text-fill: white;");
        happinessLabel.setStyle("-fx-text-fill: white;");
        familyLabel.setStyle("-fx-text-fill: white;");

    }

    public static void main(String[] args) {
        launch(args);
    }
}
