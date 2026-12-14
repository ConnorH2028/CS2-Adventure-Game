
import java.util.Scanner;
public class Main
{
   public static void main(String []args)
   {
      System.out.println("Starting a new adventure...\n");
      String command = "";

      // ============================================================
      //  MELTDOWN
      //  Mission: find the corium in the basement, take a photo,
      //  and make it back to the exit. Follow the facility map!
      // ============================================================
        System.out.println("You stand at the ENTRANCE of the wrecked power plant. You hold a docimeter in one hand and a camera in the other.");
      System.out.println("Your dosimeter reads 0 R. The entrence is tall and collapsed with many pices of the building scattered around the floor.");
      // STEP #2: Get user command 
      command = getCommand("Do you enter the plant? (y/n)");
      // STEP #3: Process user command
      if (command.equals("y"))
      {
         System.out.println("You walk into the WEST CORRIDOR. Dosimeter: 5 R.");
         
         command = getCommand("Go (n) Turbine Hall, (s) Locker Room, or (e) Deaerator Corridor?");

         while (command.equals("n")||command.equals("s")){
            if (command.equals("n")){
               System.out.println("TURBINE HALL. Dosimeter: 60 R.");
               System.out.println("The room is dark with heavy machinery parts scatter all over the place. The tirbines damaged byeonder repair.");
               System.out.println("You head back to the West Corridor.");
            }
            else if(command.equals("s")){
                 System.out.println("LOCKER ROOM. Dosimeter: 15 R.");

               command = getCommand("Do you search the lockers? (y/n)");
               if (command.equals("y"))
                   {
                  System.out.println("You find a photo of a plant worker who was here during the nigh to the explosion. You put it in your pokets and head back out of the room.");
               }
               else if (command.equals("n"))
               {
                  System.out.println("You decided not to look into the lockers. And head back to the West Corridor.");
               }
               else
               {
                  System.out.println("Bad input. You head back to the West Corridor.");
               }
            }

            
            command = getCommand("Go (n) Turbine Hall, (s) Locker Room, or (e) Deaerator Corridor?");
         }
         if (command.equals("e"))
         
         {
            System.out.println("DEAERATOR CORRIDOR. Pipes hang from the ceiling. Dosimeter: 25 R.");
            
                           command = getCommand("Go (n) Control Room, (s) Reactor Hall, or (e) East Corridor?");

            // Keep coming back to the Deaerator Corridor while the player visits the Control Room
            while (command.equals("n"))
            {
               System.out.println("CONTROL ROOM. Dosimeter: 20 R.");
               System.out.println("You enter the control room where the accident started as you seen the pannels all shater and lifeless after the inital explosion.");

               command = getCommand("Do you check the control panel? (y/n)");
               if (command.equals("y"))
               {
                  System.out.println("TODO: what do you find on the control panel?");
               }
               else if (command.equals("n"))
               {
                  System.out.println("You decide not to touch anything.");
               }
               else
               {
                  System.out.println("Bad input.");
               }

               System.out.println("You head back to the DEAERATOR Corridor.");

               // Ask again -- lets the player choose again!
               command = getCommand("Go (n) Control Room, (s) Reactor Hall, or (e) East Corridor?");
            }

            if (command.equals("s"))
            {
               System.out.println("REACTOR HALL. Your dosimeter jumps to 10,000 R!");
               System.out.println("The room is cover in rubble as you see the lid of the reacor core flung wide open. You vision blurs as the radiation destoryes you interal body in. the molecular level. The radiation is too strong -- you collapse.");
               System.out.println("GAME OVER. Press RUN to restart!");
            }
            else if (command.equals("e"))
            {
               System.out.println("EAST CORRIDOR. Dosimeter: 10 R. You see the STAIRS at the end.");
               
               command = getCommand("Do you go down the stairs to the basement? (y/n)");
               if (command.equals("y"))
               {
                  System.out.println("BASEMENT -- EAST LOWER CORRIDOR. Water drips. Dosimeter: 80 R.");
                  
                  command = getCommand("Go (n) Cable Room or (w) Center Lower Corridor?");
                  if (command.equals("n"))
                  {
                     System.out.println("The Cable Room is blocked by RUBBLE.");
                     System.out.println("You tried to clear the rubble but acidentally touched a eletrical wire and eletrocuted your self, you died. GAME OVER. Press RUN to restart! ");
                  }
                  else if (command.equals("w"))
                  {
                     System.out.println("CENTER LOWER CORRIDOR. Dosimeter: 150 R and clicking faster...");
                     
                     command = getCommand("Go (n) Sub-Reactor Room or (s) Steam Distribution Corridor?");
                     if (command.equals("n"))
                     {
                        System.out.println("SUB-REACTOR ROOM. Dosimeter: 13,000 R!!!");
                        System.out.println("GAME OVER. Press RUN to restart!");
                     }
                     else if (command.equals("s"))
                     {
                        System.out.println("STEAM DISTRIBUTION CORRIDOR. There it is -- the CORIUM.");
                        System.out.println("The solid glass like structure seemed to leaked from the reactor above. Your vision starts to get blurry as or dosimeter gose off like crazy. You only have a short time before you life will be cut in half or worse.");
                        
                        command = getCommand("Do you take a photo of the corium? (y/n)");
                        if (command.equals("y"))
                        {
                           System.out.println("*CLICK* Photo taken! Your dosimeter passes 10,000 R!");
                           System.out.println("You only have a few minutes to get out of the room!");
                           
                           command = getCommand("Run back (n) the way you came, or (w) through the Bubbler Pool?");
                           if (command.equals("n"))
                           {
                              System.out.println("You head up the stairs and through the hallway as the longer you stay the more likely you life will be cut short.");
                              System.out.println("You burst outside with the photo. MISSION COMPLETE!");
                           }
                           else if (command.equals("w"))
                           {
                              System.out.println("The flooded pool slows you down... too much radiation.");
                              System.out.println("GAME OVER. Press RUN to restart!");
                           }
                           else
                           {
                              System.out.println("Bad input. Press RUN to restart!");
                           }
                        }
                        else if (command.equals("n"))
                        {
                           System.out.println("You hesitate too long next to the corium...");
                           System.out.println("GAME OVER. Press RUN to restart!");
                        }
                        else
                        {
                           System.out.println("Bad input. Press RUN to restart!");
                        }
                     }
                     else
                     {
                        System.out.println("Bad input. Press RUN to restart!");
                     }
                  }
                  else
                  {
                     System.out.println("Bad input. Press RUN to restart!");
                  }
               }
               else if (command.equals("n"))
               {
                  System.out.println("You head back to the entrence and you comander repremand you for failing the task. Mission Failed. Press Run to restart!");
               }
               else
               {
                  System.out.println("Bad input. Press RUN to restart!");
               }
            }
            else
            {
               System.out.println("Bad input. Press RUN to restart!");
            }
         }
         else
         {
            System.out.println("Bad input. Press RUN to restart!");
         }
      }
      else if (command.equals("n"))
      {
         System.out.println("You turn around and leave. Mission abandoned.");
      }
      else
      {
         System.out.println("Bad input. Press RUN to restart!");
      }

   } // END OF MAIN METHOD

   /** Method to prompt & process input for the next command
     * @param prompt to display to user, asks for specific input
     * @return user's input command as a lowercase String
     */
   public static String getCommand(String prompt)
   {
      System.out.println("\n▶▶▶ " + prompt);
      Scanner scan = new Scanner(System.in);
      String command = scan.nextLine().toLowerCase();
      // scan.close();  <-- removed: closing it crashes the game on the 2nd question
      return command;
   } // END OF METHOD
} // END OF CLASS

