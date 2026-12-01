//4-6 rooms

import java.util.*;
import org.code.theater.*;
import org.code.media.*;

public class Dungeon {
    // Instance variables
    private String temp;
    private static Player character;
    private String[][] rooms;
    private ArrayList<String> theVoid;
    private String[] interactible;
    //private String[] story;
    private String[] sailing;

      // Interactibles
    private String key, door, lockedDoor, table, fireplace, book, sail;
private boolean keyNear, doorNear, lockedDoorNear, tableNear, fireplaceNear, bookNear, sailNear;

      // Global Scene Object avoids not allowed repeated playScenes() issue which would cause error
    private static Scene myScene = new Scene();

      // One shared Scanner: closing any Scanner on System.in closes it for the whole game
    private static Scanner scan = new Scanner(System.in);

    Dungeon() {
        /*story = new String[2];
        story[0] = "You awaken in a cold, dim room, you have no memory of your life, or perhaps a past life? ";
        story[1] = "You find a key on the floor, along with gears and a lamp on the table, all of which you collect. " +
                                "There's also a picture frame turned upside-down, you turn it over and see it's a picture of you and... " +
                                "someone else. But the other half was torn away, at some point.",
                                "You go over to the door, it's locked, " +
                                "but you can hear a vicious storm outside. You unlock the door and go out into the vicous winds, waves and pouring rain. ",

                                "Peering down you see the salty waves crashing on sharp rocks and spraying up into your face. "+
                                "Something tells you this is the coldest you've ever felt, as your light guides you toward another door. ",

                                "Thankfully it's unlocked, your lamp is out from all the rain.",

                                "You walk through to see a dimly lit hall with candles on the walls. " +
                                "The warm flames dance almost mockingly as you shiver, but they show you another door. ",

                                "In this room you see only a larger table with food and a fireplace setting your lamp on the mantle " +
                                "a door opens on the opposite wall. You grab some of the warm, fresh food. You're in a kind of library" +
                                "You grab a book off a shelf and open it only to find that you can't read" + //1st hint
                                "Suddenly everything is dark and you feel yourself falling." +

                                "You hit the ground and die" +
                                "You're startled awake, you're in the first room again with the book in your hand." + //2nd hint
                                "What is going on you wonder. " +
                                "Your lamp is lit but it's on the table again, curious. " +

                                "Returning to the room with the fireplace you investigate the wall opposite the door. " +
                                "You see markings that previously weren't there. " +
                                "You see a familiar mark that matches the shape of the gear. " +
                                "Upon inserting the gear the wall opens, what is wrong with these walls?!" +

                                "You're in a hall of mirrors now. Touching a mirror sucks you in and spits you back out through the opposite mirror. " +
                                "You make it to the end of the hall and to the next room. " +

                                "A mirror maze, wonderful..." +
                                "You step on an odd tile and get spat out at the beginning of the maze, great." +
                                "You exit the maze and find yourself at a dock with a small little dingey with a patchwork sail tethered to a wooden pole. " +
                                "The storm continues to rage... " +

                                "You board the raft and set sail." +
                                "You see a hideous figure on the horizon and with no control you are pushed toward it by the wind and waves." +
                                "(insert cthulu picture)" +
                                "As you are forced to stare at him you try to hold up your lamp, letting you live temporarily until he comes bcak or the boat breaks" +
                                "if the boat breaks you die and start over. "+
                                "Staring into his eyes for a long enough period of time everything turns pitch-black " +

                                "You find yourself standig on near-still water as though it were solid ground, you now have a lighter" +
                                "A pale figure stands in the distance, the other person in the picture" +
                                "You try running away but move nowhere, you sink and die and wake up at the very beginning. " +
                                "You walk towards it quickly and start sinking and drown." +
                                "You make it to the mysterious figure and it's  a disfigured you and it starts chasing you" +
                                "It catches you and you die" +
                                "You use the lighter to light your lamp the figure dies." +
                                "You awaken in your own bed on a ship at sea after the nightmare";*/

        rooms = new String[25][8]; //Declare the array for the 1st level
        rooms[0] = new String[]{"O", " ", " ", " ", " "}; //Assign first row
        theVoid = new ArrayList<String>(); //Declare the arrayLIst for the 3rd level
        Collections.addAll(theVoid, rooms[0]); //assign 1st row of first level to 3rd level

        sailing = new String[5];
        sailing[0] = "You set sail on the turbulent waters";
        sailing[1] = "You see a hideous figure on the horizon and with no control you are pushed toward it by the wind and waves."; //set image to cthulu!
        sailing[2] = "As you are forced to stare at it you try to hold up your lamp, it leaves, letting you live"; //temporarily until he comes back or the boat breaks (rNum)
        sailing[3] = "Your boat breaks and you are only able to stay above the waves for so long before you sink and all of the air in your body departs and your vision turns black."; //restart
        sailing[4] = "You stare into his eyes and everything turns pitch black";

        key = "~"; door = "D"; lockedDoor = "@"; table = "[]"; fireplace = "[%"; book = "B"; sail = "S";
        interactible = new String[]{key, door, lockedDoor, table, fireplace, book, sail};
        keyNear = true;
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

        temp = " ";
    }

    public void setLocation(int incX, int incY) {
        int y = character.getY();
        int x = character.getX();
        rooms[y][x] = temp;
        temp = rooms[y + incY][x + incX];
        rooms[y + incY][x + incX] = "x";
        character.updateLocation(x + incX, y + incY);
    }

    public void toPrint() {
      //1st room - complete
      //2nd room - complete
      //door to 3rd room dysfunctional, like me
      int y = character.getY();
      int x = character.getX();
      if(character.getLevel() == 1){
        if(x == 4 && y == 2){ //room 1 & 2
          for (int i = 0; i <= 4; i++) {
            for(String str : rooms[i]){
              System.out.print(str);
            }
            System.out.println();
          }
        }else if(x == 2 && y == 10){ //room 4 & 5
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
          for(int i = 13; i <= 17; i++){
            System.out.println(String.join("", rooms[i]));
          }
        }else if(y >= 18){//dock & sea
          for(int i = 17; i <= 22; i++){
            System.out.println(String.join("", rooms[i]));
          }
        }

        keyNear = isNear(key);
        doorNear = isNear(door);
        lockedDoorNear = isNear(lockedDoor);
        tableNear = isNear(table);
        bookNear = isNear(book);
        fireplaceNear = isNear(fireplace);
        sailNear = isNear(sail);
        for (String str : interactible) {
          if (isNear(str)) {
            System.out.println("Interact?");
            break;
          }
        }
      }
    }

    private boolean isNear(String item) {
        int y = character.getY();
        int x = character.getX();
        return rooms[y+1][x].equals(item) || rooms[y][x+1].equals(item) || rooms[y-1][x].equals(item) || rooms[y][x-1].equals(item);
    }

    public void updateScreen(String input) {
        //player movement logic
        if ((input.equals("left") || input.equals("l")) && (rooms[character.getY()][character.getX()-1].equals(" ") ||
                                                            rooms[character.getY()][character.getX()-1].equals("#") ||
                                                            rooms[character.getY()][character.getX()-1].equals("T"))) {
            setLocation(-1, 0);
        } else if ((input.equals("right") || input.equals("r")) && (rooms[character.getY()][character.getX()+1].equals(" ") ||
                                                                    rooms[character.getY()][character.getX()+1].equals("#") ||
                                                                    rooms[character.getY()][character.getX()+1].equals("T"))) {
            setLocation(1, 0);
        } else if ((input.equals("down") || input.equals("d")) && (rooms[character.getY()+1][character.getX()].equals(" ") ||
                                                                   rooms[character.getY()+1][character.getX()].equals("#") ||
                                                                   rooms[character.getY()+1][character.getX()].equals("T"))) {
            setLocation(0, 1);
        } else if ((input.equals("up") || input.equals("u")) && (rooms[character.getY()-1][character.getX()].equals(" ") ||
                                                                 rooms[character.getY()-1][character.getX()].equals("#") ||
                                                                 rooms[character.getY()-1][character.getX()].equals("T"))) {
            setLocation(0, -1);
        } else if (keyNear && (input.equals("collect key") || input.equals("ck"))) {
            character.setKey(1);
            rooms[1][2] = " ";
        } else if(bookNear && (input.equals("investigate bookshelf") || input.equals("ib"))){
          System.out.println("You find a book that you can't read, but somehow know is called \'Call of Cthulhu\'. Collect?");
          String answer = scan.nextLine();
          if (answer.equals("yes") || answer.equals("y")){
            character.setBooks(1);
            rooms[character.getY()][character.getX()+1] = "]";
          }
        } else if (doorNear && (input.equals("open door") || input.equals("od"))) { //open regular door
            if(door.equals(rooms[character.getY()][character.getX()+1]))
              rooms[character.getY()][character.getX()+1] = " ";
            else if(door.equals(rooms[character.getY()][character.getX()-1]))
              rooms[character.getY()][character.getX()-1] = " ";
            else if(door.equals(rooms[character.getY()+1][character.getX()]))
              rooms[character.getY()+1][character.getX()] = " ";
            else if(door.equals(rooms[character.getY()-1][character.getX()]))
              rooms[character.getY()-1][character.getX()] = " ";
        } else if (lockedDoorNear && (input.equals("open locked door"))) {
            if(character.getKeys() > 0 && character.getX() == 3 && character.getY() == 2){
              character.setKey(-1);
              rooms[2][4] = " ";
            }else{
                System.out.println("The door is locked.");
            }
        } else if (tableNear && (input.equals("investigate table") || input.equals("it"))) {
            if(rooms[1][1].equals("[]") && character.getY() == 1 && character.getX() == 2){
              System.out.println("You find a pile of gears. Collect?");
              String answer = scan.nextLine();
              if (answer.equals("yes") || answer.equals("y")){
                character.setGears(1);
                rooms[1][1] = "{}";
              }
            }else if(rooms[2][1].equals("[]") && character.getY() == 2 && character.getX() == 2){
              System.out.println("You find a lit lamp. Collect?");
              String answer = scan.nextLine();
              if (answer.equals("yes") || answer.equals("y")){
                character.setHasLamp(true);
                rooms[2][1] = "{}";
              }
            }else{
              System.out.println("There is nothing on this table.");
            }
        }else if(fireplaceNear && (input.equals("investigate fireplace") || input.equals("if"))){
          System.out.println("You see a fireplace and a mantel with a carving in the shape of a book.");
          if(character.getBooks() > 0){
            System.out.println("Place book?");
            String answer = scan.nextLine();
            if (answer.equals("yes") || answer.equals("y")){
              character.setBooks(-1);
              rooms[character.getY()][0] = "[B";
              rooms[10][2] = " ";
            }
          }else{
            System.out.println("There must be a book somewhere around here");
          }
        }else if(sailNear && (input.equals("set sail") || input.equals("ss"))){
          System.out.println(sailing[0]);
          character.nextLevel();
        }else{
            System.out.println("Invalid");
        }
    }

    public static void draw(String img) {
        myScene.drawImage(img, -40, 0, 550);
        myScene.pause(100);
    }

    public static void main(String[] args) {
      Dungeon dungeon = new Dungeon();

      character = new Player(); //room 1
      //character = new Player(6,5, 1); //room 2
      //character = new Player(1,5,1); //room 3
      //character = new Player(1,7,1,1,true,1); //room 4

      dungeon.setLocation(0, 0);
      boolean bool = true;
      while (character.getAlive() && character.getEnd() == false && character.getQuit() == false) {
        if(character.getLevel() == 1){
          draw("StromyNightRuins.png");
        } else if(character.getLevel() == 2){
          draw("cthulhu.jpeg"); // Draw image without playing scenes yet
        }
        dungeon.toPrint();
        String input = scan.nextLine();

        while(bool){
          Theater.playScenes(myScene);
          bool = false;
        }
        /*if(rooms[character.getY()][character.getX()].equals("T")){

        }else*/ if (input.equals("take inventory")) {
                character.toPrint();
        } else {
          dungeon.updateScreen(input);
        }

        }

      if(!character.getAlive()){
      System.out.println("YOU DIED!");
      }else if(character.getEnd()){
        System.out.println("THE END");
      }else if(character.getQuit()){
        System.out.println("YOU SUCK!!!");
      }
        // **Play scenes only once at the end to fix the error**

      scan.close();
    }
}
