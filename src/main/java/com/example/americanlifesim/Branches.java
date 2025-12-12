package com.example.americanlifesim;

import javafx.scene.image.ImageView;

public class Branches {
    private String gameText;
    private String[] choiceOptions;
    private Branches[] nextBranch;
    private ImageView[] branchImage;

    private int wealthUpdate;
    private int happinessUpdate;
    private int familyUpdate;
    private int ageUpdate;

    public Branches(String gameText, String[] choiceOptions,  ImageView[] branchImage ,Branches[] nextBranch, int wealthUpdate, int happinessUpdate, int familyUpdate, int ageUpdate) {
        this.gameText = gameText;
        this.choiceOptions = choiceOptions;
        this.branchImage = branchImage;
        this.nextBranch = nextBranch;
        this.wealthUpdate = wealthUpdate;
        this.happinessUpdate = happinessUpdate;
        this.familyUpdate = familyUpdate;
        this.ageUpdate = ageUpdate;
    }

    public Branches(String gameText, String[] choiceOptions, ImageView[] branchImage, Branches[] nextBranch) {
        this(gameText, choiceOptions, branchImage, nextBranch,0 ,0, 0,0);
    }

    public String getGameText() {
        return gameText;
    }

    public String[] getChoiceOptions() {
        return choiceOptions;
    }

    public Branches getNextBranch(int index) {
        if (index >= 0 && index < nextBranch.length) {
            return nextBranch[index];
        }
        return null;
    }

    public ImageView[] getBranchImage() {
        return branchImage;
    }

    public void updatePlayer(Person person) {
        person.setWealth(person.getWealth() + wealthUpdate);
        person.setHappiness(person.getHappiness() + happinessUpdate);
        person.setFamily(person.getFamily() + familyUpdate);
        person.setAge(person.getAge() + ageUpdate);

        int prevAge = person.getAge();
        person.setAge(prevAge + ageUpdate);

        if (person.getSalary() > 0 && ageUpdate > 0) {
            int income = person.getSalary() * ageUpdate;
            person.setWealth(person.getWealth() + income);
        }
        if (gameText.contains("programmer")) {
            person.setSalary(20);
        } else if (gameText.contains("engineer")) {
            person.setSalary(20);
        } else if (gameText.contains("car salesman!")){
            person.setSalary(5);
        } else if (gameText.contains("Trucker")){
            person.setSalary(15);
        } else if (gameText.contains("management")){
            person.setSalary(20);
        } else if (gameText.contains("sensei")){
            person.setSalary(5);
        } else if (gameText.contains("fired")){
            person.setSalary(0);
        }
    }
}
