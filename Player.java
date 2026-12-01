// Stores the player's position, inventory and status.
class Player{
  //private instance variables
    //ints
  // x, y: column and row on the map; keys, gears, books: how many are held;
  // level: current level
  private int x, y, keys, gears, level, books;
    //previous location, Integers
  // Not set to a position anywhere yet
  private Integer prevX, prevY;
    //booleans
  // alive, end, quit: any change here can stop the game loop
  // hasLamp: lamp collected; lampLit and cold are not used by the game yet
  private boolean alive, end, hasLamp, lampLit, cold, quit;

  // Normal start: position (2,2) on level 1 with an empty inventory
  public Player(){ //no-argument constructor
    x = y = 2;
    level = 1;
    prevX = null;
    prevY = null;
    alive = lampLit = true;
    keys = gears = books = 0;
    hasLamp = end = cold = quit = false;
  }

  // Test start: begins with 1 gear and the lamp
  public Player(int x, int y, int level){ //for debugging primarily, to set location and level
    this.level = level;
    this.x = x;
    this.y = y;
    keys = books = 0;
    gears = 1;
    end = quit = false;
    alive = lampLit = hasLamp = true;
    prevX = prevY = null;
  }

  // Test start: k = keys, g = gears, l = whether the player has the lamp
  public Player(int x, int y, int k, int g, boolean l, int level){ //for debugging, to set location and inventory
    this.level = level;
    this.x = x;
    this.y = y;
    books = 0;
    keys = k;
    gears = g;
    hasLamp = l;
    end = quit = false;
    alive = lampLit = true;
    prevX = prevY = null;
  }

  // Getters
  public int getBooks(){
    return books;
  }

  public int getX(){
    return x;
  }

  public int getY(){
    return y;
  }

  // getPrevX and getPrevY would crash if called now, because the values are null
  public int getPrevX(){
    return prevX;
  }

  public int getPrevY(){
    return prevY;
  }

  public boolean getAlive(){
    return alive;
  }

  public boolean getEnd(){
    return end;
  }

  public boolean getQuit(){
    return quit;
  }

  public boolean getHasLamp(){
    return hasLamp;
  }

  public int getKeys(){
    return keys;
  }

  public int getLevel(){
    return level;
  }

  // Moves the player up one level
  public void nextLevel(){
    level += 1;
  }

  // setKey, setGears and setBooks add to the current count
  // (pass a negative number to remove items)
  public void setKey(int x){
    keys += x;
  }

  public void setGears(int x){
    gears += x;
  }

  // Status setters
  public void setAlive(boolean bool){
    alive = bool;
  }

  public void setHasLamp(boolean has){
    hasLamp = has;
  }

  public void setEnd(boolean bool){
    end = bool;
  }

  public void setQuit(boolean bool){
    quit = bool;
  }

  // Adds b books (negative removes)
  public void setBooks(int b){
    books += b;
  }

  // Saves the new position. The map itself is updated by Dungeon.setLocation.
  public void updateLocation(int x, int y){
    this.x = x;
    this.y = y;
  }

  // Prints location and inventory for "take inventory"
  public void toPrint(){
    System.out.println();
    System.out.println("Location: ("+x+","+y+")\nAlive: " + alive + "\nInventory: \n\tGears: " + gears + "\n\tKeys: " + keys + "\n");
    if(hasLamp){
      System.out.println("\tLamp");
    }
    if(books > 0){
      System.out.println("\tbook(s): " + books);
    }
  }
}
