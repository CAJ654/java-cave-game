import java.util.*;

// Level 1: its map, object symbols, map views and object interactions.
public class Level1 {
    // The whole map, indexed as rooms[y][x] (row first, then column)
    String[][] rooms;
    // Every symbol that makes "Interact?" appear
    private String[] interactible;
      // Interactibles
    // The map symbol for each interactible object, and one flag for each
    // that is true while the player is directly beside it
    private String key, door, lockedDoor, table, fireplace, book, sail;
private boolean keyNear, doorNear, lockedDoorNear, tableNear, fireplaceNear, bookNear;
    boolean sailNear;

    // Sets up the map and the object symbols.
    Level1() {
        rooms = new String[25][8]; //Declare the array for the 1st level
        // Map symbols: ~ key, D door, @ locked door, [] table, [% fireplace, B bookshelf, S boat
        key = "~"; door = "D"; lockedDoor = "@"; table = "[]"; fireplace = "[%"; book = "B"; sail = "S";
        interactible = new String[]{key, door, lockedDoor, table, fireplace, book, sail};
        keyNear = true;
        // Map legend: x = player, {} = emptied table, w/W = water, # = boat deck.
        // Players can only walk onto " ", "#" and "T"; every other symbol blocks movement.
        // Assign values row by row, (y,x)
            //y             //x: 0     1    2    3    4    5    6    7
        rooms[0] = new String[]{"//", "=", "=", "=", "\\","-", "-", "-"};
        rooms[1] = new String[]{"|", "[]", "~", " ", "|", " ", " ", "'"};
        rooms[2] = new String[]{"|", "[]", " ", " ", "@", " ", " ", "'"};
        rooms[3] = new String[]{"|", "[]", " ", " ", "|", " ", " ", "'"};
        rooms[4]= new String[]{"\\\\","=", "=", "=", "/", " ", " ", "'"};
        rooms[5] = new String[]{"||", " ", " ", " ", "D", " ", " ", "'"};
        rooms[6] = new String[]{"||", "D", "=", "=", "|", "-", "-", "'"};
        rooms[7] = new String[]{"||", " ", " ", "B", "|", "w", "w", "w"};
        rooms[8] = new String[]{"[%", " ", " ", "B", "|", "w", "W", "W"};
        rooms[9] = new String[]{"||", " ", " ", " ", "|", "w", "W", "W"};
        rooms[10]= new String[]{"||", "+", "+", "+", "|", "w", "W", "W"};
        rooms[11]= new String[]{"|[", " ", " ", " ", "\\", "=", "=", "]|"};
        rooms[12]= new String[]{"|[", " ", " ", " ", " ", " ", " ", "]|"};
        rooms[13]= new String[]{"|[", "-", "-", "-", " ", " ", " ", "]|"};
        rooms[14]= new String[]{"|[", " ", "T", "T", " ", " ", "_", "]|"};
        rooms[15]= new String[]{"|[", " ", " ", " ", "_", "_", "=", "]|"};
        rooms[16]= new String[]{"|[", "D", "D", "D", "=", "=", "=", "]|"};
        rooms[17]= new String[]{"|[", "T", " ", "T", "=", "=", "=", "]|"};
        rooms[18]= new String[]{"|w", "w", " ", " ", "w", "w", "w", "w"};
        rooms[19]= new String[]{"|w", "w", " ", "t", "w", "w", "w", "w"};
        rooms[20]= new String[]{"|w", "#", "#", "#", "w", "w", "w", "w"};
        rooms[21]= new String[]{"|w", "#", "S", "#", "w", "w", "w", "w"};
        rooms[22]= new String[]{"|w", "#", "#", "#", "w", "w", "w", "w"};
        rooms[23]= new String[]{"|w", "w", "w", "w", "w", "w", "w", "w"};
    }

    // Prints the part of the map around the player, then updates the nearby-object flags.
    public void toPrint(Player character) {
      int x = character.getX();
      int y = character.getY();
      //1st room - complete
      //2nd room - complete
      //door to 3rd room dysfunctional, like me
      // The branches below are checked in order and the first match wins,
      // so the special positions come before the general areas
        if(x == 4 && y == 2){ //room 1 & 2
          // Standing just left of the locked door: show all of rows 0-4
          for (int i = 0; i <= 4; i++) {
            for(String str : rooms[i]){
              System.out.print(str);
            }
            System.out.println();
          }
        }else if(x == 2 && y == 10){ //room 4 & 5
          // Rows 6-9 of room 4, then rows 10-13, so row 10 prints only once
          for(int i = 6; i <= 9; i++){
            for(int t = 0; t <= 4; t++){
              System.out.print(rooms[i][t]);
            }
            System.out.println();
          }
          for(int i = 10; i <= 13; i++){
            for(int t = 0; t <= 7; t++){
              System.out.print(rooms[i][t]);
            }
            System.out.println();
          }
        }else if (x <= 4 && y <= 4) { //room 1
          for (int i = 0; i <= 4; i++) {//loops through arrays in 2D array
            for (int t = 0; t <= 4; t++) {//loops through items in array
              System.out.print(rooms[i][t]);
            }
          System.out.println();
          }
        }else if(x == 4 && y == 5){ //room 2 & 3, full
          //print "  ", " ", " ", " ", " " room 2 while y < 4, then print row 4, 5, & 6 in full
          for(int i = 0; i <= 3; i++){
            // Pad the left side so room 2 lines up above room 3
            System.out.print("     ");
            for(int t = 4; t <= 7; t++){
              System.out.print(rooms[i][t]);
            }
            System.out.println();
          }
          for(int i = 4; i <= 6; i++){ //full room 3 & bottom of room 2
            for(String str : rooms[i]){
              System.out.print(str);
            }
            System.out.println();
          }
        }else if((y == 5 || y == 6) && x < 4){//room 3
          for(int i = 4; i <= 6; i++){
            for(int t = 0; t < rooms[0].length; t++){
              System.out.print(rooms[i][t]);
            }
            System.out.println();
          }
          if(y == 6 && x == 1){//room 3 & 4
            for(int i = 7; i <= 10; i++){
              for(int t = 0; t <= 4; t++){
                System.out.print(rooms[i][t]);
              }
              System.out.println();
            }
          }
        }else if(x >= 5 && y <= 6){ //room 2
          for(int i = 0; i <= 6; i++){
            for(int t = 4; t <= 7; t++){
              System.out.print(rooms[i][t]);
            }
            System.out.println();
          }
          // "_" tiles are drawn as blank space in this view
          for(int i = 7; i <= 11; i++){
            for(int t = 4; t <= 7; t++){
              if(!rooms[i][t].equals("_")){
                System.out.print(rooms[i][t]);
              }else{
                System.out.print(" ");
              }
            }
            System.out.println();
          }
        }else if( y >= 6 && y <= 10){ //room 4
          for(int i = 6; i <= 10; i++){
            for(int t = 0; t <= 4; t++){
              System.out.print(rooms[i][t]);
            }
            System.out.println();
          }
        }else if(y >= 11 & y <= 13){//room 5
          for(int i = 10; i <= 13; i++){
            for(int t = 0; t <= 7; t++){
              System.out.print(rooms[i][t]);
            }
            System.out.println();
          }
        }else if(y >= 14 && y <= 17){//rows below room 5
          // String.join prints a whole row as one line
          for(int i = 13; i <= 17; i++){
            System.out.println(String.join("", rooms[i]));
          }
        }else if(y >= 18){//dock & sea
          for(int i = 17; i <= 22; i++){
            System.out.println(String.join("", rooms[i]));
          }
        }


        // Check each object separately so that one nearby object can't hide another
        keyNear = isNear(character, key);
        doorNear = isNear(character, door);
        lockedDoorNear = isNear(character, lockedDoor);
        tableNear = isNear(character, table);
        bookNear = isNear(character, book);
        fireplaceNear = isNear(character, fireplace);
        sailNear = isNear(character, sail);
        // Print the prompt only once, even if several objects are nearby
        for (String str : interactible) {
          if (isNear(character, str)) {
            System.out.println("Interact?");
            break;
          }
        }
    }

    // True if the item is directly above, below, left or right of the player (not diagonal).
    private boolean isNear(Player character, String item) {
        int y = character.getY();
        int x = character.getX();
        return rooms[y+1][x].equals(item) || rooms[y][x+1].equals(item) || rooms[y-1][x].equals(item) || rooms[y][x-1].equals(item);
    }

    // Carries out a level 1 object command. Returns false if the command is unknown
    // or can't be used from here.
    public boolean interact(String input, Player character, Scanner scan) {
        if (keyNear && (input.equals("collect key") || input.equals("ck"))) {
            // Add one key and clear it from the map
            character.setKey(1);
            rooms[1][2] = " ";
        // Each interaction below needs its object to be beside the player
        } else if(bookNear && (input.equals("investigate bookshelf") || input.equals("ib"))){
          // Only the bookshelf to the player's right is changed when collected
          System.out.println("You find a book that you can't read, but somehow know is called \'Call of Cthulhu\'. Collect?");
          String answer = scan.nextLine();
          if (answer.equals("yes") || answer.equals("y")){
            character.setBooks(1);
            rooms[character.getY()][character.getX()+1] = "]";
          }
        } else if (doorNear && (input.equals("open door") || input.equals("od"))) { //open regular door
            // Remove the door, checking right, left, below, then above
            if(door.equals(rooms[character.getY()][character.getX()+1]))
              rooms[character.getY()][character.getX()+1] = " ";
            else if(door.equals(rooms[character.getY()][character.getX()-1]))
              rooms[character.getY()][character.getX()-1] = " ";
            else if(door.equals(rooms[character.getY()+1][character.getX()]))
              rooms[character.getY()+1][character.getX()] = " ";
            else if(door.equals(rooms[character.getY()-1][character.getX()]))
              rooms[character.getY()-1][character.getX()] = " ";
        } else if (lockedDoorNear && (input.equals("open locked door"))) {
            // Needs a key and the exact spot left of the door. Using the key removes it.
            if(character.getKeys() > 0 && character.getX() == 3 && character.getY() == 2){
              character.setKey(-1);
              rooms[2][4] = " ";
            }else{
                System.out.println("The door is locked.");
            }
        } else if (tableNear && (input.equals("investigate table") || input.equals("it"))) {
            // The player must be directly right of a table to find its item.
            // Top table: gears
            if(rooms[1][1].equals("[]") && character.getY() == 1 && character.getX() == 2){
              System.out.println("You find a pile of gears. Collect?");
              String answer = scan.nextLine();
              if (answer.equals("yes") || answer.equals("y")){
                character.setGears(1);
                rooms[1][1] = "{}";
              }
            }else if(rooms[2][1].equals("[]") && character.getY() == 2 && character.getX() == 2){
              // Middle table: lamp
              System.out.println("You find a lit lamp. Collect?");
              String answer = scan.nextLine();
              if (answer.equals("yes") || answer.equals("y")){
                character.setHasLamp(true);
                rooms[2][1] = "{}";
              }
            }else{
              // Any other table that is still [] has nothing
              System.out.println("There is nothing on this table.");
            }
        }else if(fireplaceNear && (input.equals("investigate fireplace") || input.equals("if"))){
          System.out.println("You see a fireplace and a mantel with a carving in the shape of a book.");
          if(character.getBooks() > 0){
            System.out.println("Place book?");
            String answer = scan.nextLine();
            if (answer.equals("yes") || answer.equals("y")){
              // Use up the book, mark it on the mantel and open the passage at (2,10)
              character.setBooks(-1);
              rooms[character.getY()][0] = "[B";
              rooms[10][2] = " ";
            }
          }else{
            System.out.println("There must be a book somewhere around here");
          }
        }else{
            return false;
        }
        return true;
    }
}
