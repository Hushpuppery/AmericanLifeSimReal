package com.example.americanlifesim;
import javafx.scene.image.ImageView;
import java.util.Random;
import java.util.Scanner;


public class Tree {

    private Random random = new Random();

    private Branches beginning;

    // Random event variables
    private Branches workBonusEvent;
    private Branches childRandomEvent;
    private Branches firedEvent;
    private Branches marriageEvent;
    private Branches robbeeryEvent;

    // supporting events
    private Branches married;
    private Branches rejected;
    // college Job  Branches
    private Branches programmingJob;
    private Branches engineerJob;
    private Branches professor;

    // workplace Job Branches
    private Branches usedCarSalesMan;
    private Branches trucker;
    private Branches manager;

    // retirement branches
    private Branches wealthyRetire;
    private Branches normalRetire;
    private Branches nursingHomeRetire;
    private Branches noChildRichR;
    private Branches noChildNormR;
    private Branches noChildNurseR;

    public Tree() {


        // Random Events code
         workBonusEvent = new Branches(
                "You were recognized at work and given a juicy bonus!",
                new String[]{"Yipee!"},
                 new ImageView[]{new ImageView(getClass().getResource("/Images/BonusWork.jpg").toExternalForm())},
                new Branches[]{randomEventSelector(), getRetirementEndingPlaceholder()},
                +10, +15, 0, +1
        );

         childRandomEvent = new Branches(
                "Surprise! your having a child!",
                new String[]{"Hooray!!"},
                 new ImageView[]{new ImageView(getClass().getResource("/Images/baby-covering-mouth.jpg").toExternalForm())},
                new Branches[]{randomEventSelector(), getRetirementEndingPlaceholder()},
                -5, +30, +2, +5
        );

         firedEvent = new Branches(
                "You were recognized at work and fired for various reasons!",
                new String[]{"Grrrr..."},
                 new ImageView[]{new ImageView(getClass().getResource("/Images/fired.jpg").toExternalForm())},
                new Branches[]{randomEventSelector(), getRetirementEndingPlaceholder()},
                0, -35, 0, +2
        );


        married  = new Branches(
                "You you got married!",
                new String[]{"Yipee!"},
                new ImageView[]{new ImageView(getClass().getResource("/Images/married.jpg").toExternalForm())},
                new Branches[]{ randomEventSelector(), getRetirementEndingPlaceholder() },
                -50, +60, 0, +2
        );

        rejected  = new Branches(
                "You ran away!",
                new String[]{"Yipee!"},
                new ImageView[]{new ImageView(getClass().getResource("/Images/angryBride.jpg").toExternalForm())},
                new Branches[]{ randomEventSelector(), getRetirementEndingPlaceholder() },
                -20, +10, 1, +2
        );

         marriageEvent  = new Branches(
                 "You found love and and getting married",
                 new String[]{"I do...", "I do.... not"},
                 new ImageView[]{new ImageView(getClass().getResource("/Images/marriage.jpg").toExternalForm())},
                 new Branches[]{ married, rejected, getRetirementEndingPlaceholder()},
                 0, 0, 0, +2
         );

         robbeeryEvent  = new Branches(
                 "Your house was broken into!",
                 new String[]{"Oh no!"},
                 new ImageView[]{new ImageView(getClass().getResource("/Images/robber.jpg").toExternalForm())},
                 new Branches[]{ randomEventSelector(), getRetirementEndingPlaceholder() },
                 -100, -55, 0, +5
         );

         // College Jobs code
        programmingJob = new Branches(
                "You decided to become a programmer!",
                new String[]{"Yipee!"},
                new ImageView[]{new ImageView(getClass().getResource("/Images/programmer.jpg").toExternalForm())},
                new Branches[]{ randomEventSelector(), getRetirementEndingPlaceholder() },
                +20, +10, 0, +4
        );

        engineerJob = new Branches(
                "You followed the path of the engineer!",
                new String[]{"Yipee!"},
                new ImageView[]{new ImageView(getClass().getResource("/Images/engineer.jpg").toExternalForm())},
                new Branches[]{randomEventSelector(), getRetirementEndingPlaceholder()},
                +20, +10, 0, +4
        );

        professor = new Branches(
                "You have decided to become a sensei!",
                new String[]{"Yipee!"},
                new ImageView[]{new ImageView(getClass().getResource("/Images/proffessor.jpg").toExternalForm())},
                new Branches[]{randomEventSelector(), getRetirementEndingPlaceholder()},
                +5, +20, 0, +4
        );

        // Workforce Job code
        usedCarSalesMan = new Branches(
                "You accidentally became a used car salesman!",
                new String[]{"meh..."},
                new ImageView[]{new ImageView(getClass().getResource("/Images/usedCarSalesman.jpg").toExternalForm())},
                new Branches[]{randomEventSelector(), getRetirementEndingPlaceholder()},
                +5, +5, 0, +2
        );

        trucker = new Branches(
                "You joined the Trucker movement",
                new String[]{" Hip hip!"},
                new ImageView[]{new ImageView(getClass().getResource("/Images/trucker.jpg").toExternalForm())},
                new Branches[]{randomEventSelector(), getRetirementEndingPlaceholder()},
                +15, +15, 0, +2
        );

        manager = new Branches(
                "You worked your up to management!",
                new String[]{"woooo..."},
                new ImageView[]{new ImageView(getClass().getResource("/Images/manager.jpg").toExternalForm())},
                new Branches[]{randomEventSelector(), getRetirementEndingPlaceholder()},
                +15, +5, 0, +4
        );

        // starting choice
        Branches workForceChoice = new Branches(
                "You decide to jump straight into the world of an adult and join the workforce.",
                new String[]{"Get a Job"},
                new ImageView[]{new ImageView(getClass().getResource("/Images/SkullToilet.jpg").toExternalForm())},
                new Branches[]{randomJobSelector()}, // random job chosen at runtime
                0, 10, 0, +1
        );

        Branches collegeChoice = new Branches(
                "You decide to follow the path of the scholar and enroll at Georgia Southern University.",
                new String[]{"Live and Learn"},
                new ImageView[]{new ImageView(getClass().getResource("/Images/GSUpicture.jpg").toExternalForm())},
                new Branches[]{randomCollegeJobSelector()}, // random college job chosen at runtime
                -10, +10, 0, +4
        );


        // retirement code

        wealthyRetire = new Branches(
                "You have decided to retire at the ripe old, very old age of 60, with plenty of wealth saved up to live nicely and family to keep company",
                new String[]{},
                new ImageView[]{new ImageView(getClass().getResource("/Images/grandparentsWKids.jpeg").toExternalForm())},
                new Branches[]{},
                0, +50, 0, +0
        );

        normalRetire = new Branches(
                "You have decided to retire at a ripe old, very old age, with your modest life savings to live happily like you've always had and family to keep company",
                new String[]{},
                new ImageView[]{new ImageView(getClass().getResource("/Images/grandsWithChildren.jpeg").toExternalForm())},
                new Branches[]{},
                0, +30, 0, +0
        );

        nursingHomeRetire = new Branches(
                "You have decided to retire at a ripe old, very old age, no money and going straight to the nursing home and family to keep company",
                new String[]{},
                new ImageView[]{new ImageView(getClass().getResource("/Images/nursingHomeKids.jpg").toExternalForm())},
                new Branches[]{},
                0, +10, 0, +0
        );

        noChildRichR = new Branches(
                "You have decided to retire at a ripe old, very old age, with plenty of wealth saved up to live nicely and die along with no posterity.",
                new String[]{},
                new ImageView[]{new ImageView(getClass().getResource("/Images/sadOldRichMan.jpg").toExternalForm())},
                new Branches[]{},
                0, +20, 0, +0
        );

        noChildNormR = new Branches(
                "You have decided to retire at a ripe old, very old age,, with your modest life savings to live happily like you've always had and family to keep you company.",
                new String[]{},
                new ImageView[]{new ImageView(getClass().getResource("/Images/childlessOldMan.jpg").toExternalForm())},
                new Branches[]{},
                0, +10, 0, +0
        );

        noChildNurseR = new Branches(
                "You have decided to retire at a ripe old, very old age, no money and going straight to the nursing home with only the fossils to keep you company.",
                new String[]{},
                new ImageView[]{new ImageView(getClass().getResource("/Images/boredOldMan.jpg").toExternalForm())},
                new Branches[]{},
                0, -20, 0, +0
        );

        // Game difficulty
        Branches richPath = new Branches(
                "Your at the crossroads of life, coming from a well off family, you have the have the opportunity to do anything you want with the support of your family, what will you do?",
                new String[]{"Go to college", "Enter the workforce immediately"},
                new ImageView[]{new ImageView(getClass().getResource("/Images/TwoPaths.jpg").toExternalForm())},
                new Branches[]{ collegeChoice, workForceChoice},
                +80, 50, 2, 9
        );

        Branches averagePath = new Branches("Your at the crossroads of life, coming from a average family, they are supporting you on whatever choice you make, how will you start life?",
                new String[]{"Go to college", "Enter the workforce immediately"},
                new ImageView[]{new ImageView(getClass().getResource("/Images/TwoPaths.jpg").toExternalForm())},
                new Branches[]{ collegeChoice, workForceChoice},
                +400, 50, 2, 9);
        Branches poorPath = new Branches("Your at the crossroads of life, coming from a humble family, should you go to college, don't expect much support, now what is your decision?",
                new String[]{"Go to college", "Enter the workforce immediately"},
                new ImageView[]{new ImageView(getClass().getResource("/Images/TwoPaths.jpg").toExternalForm())},
                new Branches[]{collegeChoice, workForceChoice},
                10, 50, 2, 9);

        beginning = new Branches(
                "Welcome to Life! Right now you are just fetus, so naturally you have nine months to decide how you will be born into this world." +
                        "You can see down below that you have four choices, simply click whichever you choose, but be careful, there is no going back, your actions, your consequences.",
                new String[]{"Upper class", "Middle class", "Lower class"},
                new ImageView[]{new ImageView((getClass().getResource("/Images/Fetus.jpg").toExternalForm()))},
                new Branches[]{richPath, averagePath, poorPath }
        );
    }
    private Branches getRetirementEndingPlaceholder() {
        return new Branches(
                "You’ve reached the end of your career path. Time to retire!",
                new String[]{"Retire"},
                new ImageView[]{},
                new Branches[]{}, // no further children
                0, 0, 0, 0
        );
    }

    // Random event selector branch
    protected Branches randomEventSelector() {
        Branches[] events = {childRandomEvent, workBonusEvent, firedEvent};
        int index = random.nextInt(events.length);
        return events[index];
    }

    // Random college job selector
    protected Branches randomCollegeJobSelector() {
        Branches[] jobs = {professor, programmingJob, engineerJob};
        int index = random.nextInt(jobs.length);
        return jobs[index];
    }

    // Random workforce job selector
    protected Branches randomJobSelector() {
        Branches[] jobs = {trucker, usedCarSalesMan, manager};
        int index = random.nextInt(jobs.length);
        return jobs[index];
    }

        public Branches getRetirementEnding(Person player) {
        // rich and children
        if (player.getWealth() >= 200 && player.getFamily() >= 2) {
            return wealthyRetire;
        }
        // Normal savings with children
        else if (player.getWealth() >= 50 && player.getFamily() >= 2) {
            return normalRetire;
        }
        // Poor with children
        else if (player.getWealth() < 50 && player.getFamily() >= 2) {
            return nursingHomeRetire;
        }
        // Wealthy but no children
        else if (player.getWealth() >= 100 && player.getFamily() <= 1) {
            return noChildRichR;
        }
        // Normal savings but no children
        else if (player.getWealth() >= 50 && player.getFamily() <= 1) {
            return noChildNormR;
        }
        // Poor and no children
        else {
            return noChildNurseR;
        }
    }
    public Branches getMarryEvent() {
        return marriageEvent;
    }


    public Branches getBeginning() {
        return beginning;
    }



}
