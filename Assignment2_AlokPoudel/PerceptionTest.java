/*
Perception Test
Alok Poudel
10/27/2023
*/

import javax.swing.*;
import java.util.*;

public class PerceptionTest {

    public static void main(String[] args) {

        ImageIcon welcome = new ImageIcon("welcome.png");
        String introMessage = "<html><h2>Welcome to Perception Test!</h2><br>"
                + "<b>In this program, you'll be guessing the type of animal, "
                + "<br>the type of activities, or which animals are engaged "
                + "<br>in which activities.</b></html>";

        JOptionPane.showMessageDialog(null, introMessage,
                "Perception Test                    Alok Poudel",
                0, welcome);

        String[] animals = {"cat", "dog", "penguin", "lion", "monkey"};
        String[] activity = {"eating", "ball", "swimming", "standing","crying"};

        ImageIcon intro = new ImageIcon("introAnimals.png");
        String prompt = "<html><b>Which perception Test would you like to "
                + "Perform?</b></html>";

        String[] choices = {"Quit", "Both", "Activity", "Animals"};

        int animalScore = 0;
        int activityScore = 0;
        int totalRounds = 0;

        while (true) {
            int choice = JOptionPane.showOptionDialog(null, 
                    prompt,"Perception Test             Alok Poudel", 
                    0, 0, intro, choices, 
                    choices[0]);

            if (choice == 0) {  
                break;
            }

            int replay;
            do {
                for (int round = 0; round < 5; round++) {
                    
                    totalRounds++;
                    
                    ImageIcon iconUnknown = new ImageIcon("unknown.png");
                    String playerChoiceAnimal = "";
                    String playerChoiceActivity = "";

                    Random randGen = new Random();
                    int randomAnimal = randGen.nextInt(animals.length);
                    int randomActivity = randGen.nextInt(activity.length);

                    if (choice == 1 || choice == 3) {
                        String unknownAnimal = "<html><b>Your card has been "
                                + "generated<br>"
                                + " What Animal do you perceive? </b></html>";
                        int animalChoice = JOptionPane.showOptionDialog(
                            null, unknownAnimal,
                            "Perception Test           Alok Poudel", 
                            0, 0, iconUnknown, 
                            animals,animals[0]);
                        
                        if (animalChoice >= 0 && animalChoice < animals.length) 
                        {
                            playerChoiceAnimal = animals[animalChoice];
                        }
                    }
                    
                    if (choice == 1 || choice == 2) {
                        String unknownActivity = "<html><b>Your card has been"
                                + " generated<br>"
                                + " What Activity do you perceive? </b></html>";
                        int activityChoice = JOptionPane.showOptionDialog(
                                null, unknownActivity,
                                "Perception Test              Alok Poudel", 
                                0, 0, iconUnknown, 
                                activity,activity[0]);
                        
                        if (activityChoice >= 0 && 
                                activityChoice < activity.length) 
                        {
                        playerChoiceActivity = activity[activityChoice];
                        }
                    }
                    
                    String fileName = "psi_cards/" + animals[randomAnimal] + 
                            "AND" + activity[randomActivity] + ".png";
                    ImageIcon icon = new ImageIcon(fileName);
                    String resultMessage = "";
                    
                    if (!playerChoiceAnimal.isEmpty()) {
                        
                        if (playerChoiceAnimal.equals(animals[randomAnimal])) {
                            resultMessage += "Animal Perception:\n    "
                                    + "You perceived: " + playerChoiceAnimal +
                                    "\n    The animal was: " 
                                    + animals[randomAnimal] + 
                                    "\nYou perceived the animal correctly!\n";
                            animalScore++;
                        } 
                        else {
                            resultMessage +="Animal Perception:\n    "
                                    + "You perceived: "+ playerChoiceAnimal + 
                                    "\n    The Animal was : "
                                    +animals[randomAnimal]+ 
                                    "\n You perceived incorrect!\n";
                        }
                    }
                    
                    if (!playerChoiceActivity.isEmpty()) {
                        
                        if (playerChoiceActivity.equals(activity[randomActivity]
                        )){
                            resultMessage +="Activity Perception:\n    "
                                    + "You perceived:" +playerChoiceActivity+
                                    "\n    The Activity was: "
                                    + activity[randomActivity] + 
                                    "\nYou perceived the Activity correctly!\n";
                            activityScore++;
                        } 
                        else {
                            resultMessage += "Activity Perception:\n    "
                                    + "You perceived: "+playerChoiceActivity+
                                    "\n    The Activity was: "
                                    + activity[randomActivity] + 
                                    "\nYou perceived incorrect!\n";
                        }
                    }
                    
                    JOptionPane.showMessageDialog(null, 
                            resultMessage, "Result       Alok Poudel"
                            , 0, icon);
                }
                
                ImageIcon resultIcon = new ImageIcon("introAnimals.png");
                
                String scoreMessage ="";
                if (choice == 1) {
                    scoreMessage = "Animal score: " + animalScore + 
                            "\nActivity score: " + activityScore;
                
                } else if (choice == 2) {
                    scoreMessage = "Activity score: " + activityScore;
                
                } else {
                    scoreMessage = "Animal score: " + animalScore;
                }
                
                String message ="Total rounds played: " + totalRounds + 
                        "\n" + scoreMessage;

                String[] replayOptions = {"Another 5 Trial", "Quit"};
                replay = JOptionPane.showOptionDialog(null, message, 
                        "Score Board             Alok Poudel",
                        0, 0, resultIcon, 
                        replayOptions, replayOptions[0]);

            } while (replay == 0);
            
            if (replay == 1) {  
                break;
            }
        }
        
        JOptionPane.showMessageDialog(null,
                "<html><b>Thank you for playing! <br> "
                        + " Perception Test </b></br>"
                        + "<h2>The Program is now terminating</h2>",
                "Game Over             Alok Poudel", 0, 
            new ImageIcon("gameOver.png"));  
    }
}