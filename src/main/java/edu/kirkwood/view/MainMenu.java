package edu.kirkwood.view;

import static edu.kirkwood.view.UIUtility.printMenu;
import static edu.kirkwood.view.UserInput.getInt;

public class MainMenu {
    /**
     * Displays the main menu and processes selections until the user quits.
     */
    public static void show() {
        String[] menuItems = {"Movies", "YOUR Data", "Quit"};
        while(true) {
            printMenu("Main Menu", menuItems);
            int choice = getInt("What would you like to search for?", true, 1, menuItems.length);
            switch(choice) {
                case 1:
                    break;
                case 2:
                    break;
                default:
                    return;
            }
        }
    }
}
