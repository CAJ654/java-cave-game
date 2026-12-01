class Player{
  //private instance variables
    //ints
  private int x, y, keys, gears, level, books;
    //previous location, Integers
  private Integer prevX, prevY;
    //booleans
  private boolean alive, end, hasLamp, lampLit, cold, quit;

  public Player(){ //no-argument constructor
    x = y = 2;
    level = 1;
    prevX = null;
    prevY = null;
    alive = lampLit = true;
    keys = gears = books = 0;
    hasLamp = end = cold = quit = false;
  }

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

  public int getBooks(){
    return books;
  }

  public int getX(){
    return x;
  }

  public int getY(){
    return y;
  }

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

  public void nextLevel(){
    level += 1;
  }

  public void setKey(int x){
    keys += x;
  }

  public void setGears(int x){
    gears += x;
  }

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

  public void setBooks(int b){
    books += b;
  }

  public void updateLocation(int x, int y){
    this.x = x;
    this.y = y;
  }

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
