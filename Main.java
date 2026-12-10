public class Main {

   public static void main(String []args) {
      System.out.println("Hello World");
   }
   import java.util.Scanner;

/*
 * ============================================================
 *  UNIT 2 PROJECT: TEXT ADVENTURE GAME -- SKELETON
 *  Fill in every TODO with YOUR OWN story from your map/flowchart.
 * ============================================================
 *
 *  STEP 0 -- PASTE YOUR FLOWCHART HERE AS A COMMENT (it keeps you on track)
 *
 *  START: [describe your location]
 *    |
 *    +-- choice "a" --> [what happens]
 *    |      +-- choice "y" --> [ENDING 1]
 *    |      +-- choice "n" --> [ENDING 2]
 *    |
 *    +-- choice "b" --> [what happens]
 *           +-- choice "y" --> [ENDING 3]
 *           +-- choice "n" --> [ENDING 4]
 */
public class Main
{
    public static void main(String[] args)
    {
        System.out.println("Starting a new adventure...\n");
        String command = ""; // stores the user's choices

        // ---------------------------------------------------------
        // SECTION 1: THE INTRO (set the scene)
        // ---------------------------------------------------------
        // TODO: Describe where the player is. 2-4 println lines is plenty.
        System.out.println("TODO: You wake up in ______. Around you, you see ______.");

        // ---------------------------------------------------------
        // SECTION 2: FIRST CHOICE (the trunk of the tree)
        // ---------------------------------------------------------
        // TODO: Change the prompt to match YOUR story and options.
        command = getCommand("Do you go (n)orth or (s)outh?");

        if (command.equals("n"))
        {
            // ===== BRANCH A =====
            System.out.println("TODO: Describe what happens when you go north.");

            // ALWAYS get a new command BEFORE opening the next if-block!
            command = getCommand("TODO: Ask the next question (y/n)");

            if (command.equals("y"))
            {
                System.out.println("TODO: ENDING 1");
                // Want to go deeper? Copy the pattern again here:
                // command = getCommand("...");
                // if (...) { ... } else if (...) { ... } else { ... }
            }
            else if (command.equals("n"))
            {
                System.out.println("TODO: ENDING 2");
            }
            else
            {
                System.out.println("That's not a valid choice. Game over!");
            }
        }
        else if (command.equals("s"))
        {
            // ===== BRANCH B =====
            System.out.println("TODO: Describe what happens when you go south.");

            command = getCommand("TODO: Ask the next question (y/n)");

            if (command.equals("y"))
            {
                System.out.println("TODO: ENDING 3");
            }
            else if (command.equals("n"))
            {
                System.out.println("TODO: ENDING 4");
            }
            else
            {
                System.out.println("That's not a valid choice. Game over!");
            }
        }
        else
        {
            // The "catch-all" for anything the player typed that you didn't plan for
            System.out.println("You can't go that way!");
        }

        // ---------------------------------------------------------
        // SECTION 3: THE END
        // ---------------------------------------------------------
        System.out.println("\nThanks for playing!");

    } // END OF MAIN METHOD

    /** Method to prompt & process input for the next command
     *  @param prompt to display to user, asks for specific input
     *  @return user's input command as a lowercase String
     *  (Keep your teacher's version of this method if it's different.)
     */
    public static String getCommand(String prompt)
    {
        System.out.println("\n>>> " + prompt);
        Scanner scan = new Scanner(System.in);
        return scan.nextLine().toLowerCase().trim();
    }

}
