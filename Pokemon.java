//package com.example;
import java.util.Random;

public class Pokemon {

  private String name;
  private int hp;
  private double atk;
  private double def;
  private double spatck;
  private double spdef;
  private double spd;
  private String type1;
  private String type2;

  private Move[] moves = new Move[4];
  private int moveCounter = 0;

  Pokemon(String name, int hp, double atk, double def, double spatck, double spdef, double spd, String type1, String type2){
    this.name = name;
    this.hp = hp;
    this.atk = atk;
    this.def = def;
    this.spatck = spatck;
    this.spdef = spdef;
    this.spd = spd;
    this.type1 = type1;
    this.type2 = type2;
  }

  public void setMove(String moveName, int bp, String moveType, String damageType){
    moves[moveCounter] = new Move(moveName, bp, moveType, damageType);
    moveCounter ++;
  }

  public int getHp(){
    return hp;
  }

  public double getAtk(){
    return atk;
  }

  public double getDef(){
    return def;
  }

  public double getSpAtk(){
    return spatck;
  }

  public double getSpDef(){
    return spdef;
  }

  public double getspd(){
    return spd;
  }

  public String getType1(){
    return type1;
  }

  public String getType2(){
    return type2;
  }

  public int getDamage(Move move, Pokemon attacker){
    if(move.getDamageType().equals("phy")){
      return (int) ((((42 * move.getBp() * (attacker.getAtk()/this.getDef()))/50) + 2) * move.getEffectiveness(this));
    } else{
      return (int) ((((42 * move.getBp() * (attacker.getSpAtk()/this.getSpDef()))/50) + 2) * move.getEffectiveness(this));
    }
  }

  public void attack(Pokemon enemy){
    // check if any moves kill (+3)
    // check if a move is super effective or not (+1, 0, -1) 
    for (int i = 0; i < moveCounter; i++) {
      if(enemy.getDamage(moves[i], this) - enemy.getHp() == 0){
        moves[i].addPoint(3);
      } else if(moves[i].getEffectiveness(enemy) > 1){ // is super effective
        moves[i].addPoint(1);
      } else if(moves[i].getEffectiveness(enemy) == 1){ // is neutral
        moves[i].addPoint(0);
      } else if(0 < moves[i].getEffectiveness(enemy) && moves[i].getEffectiveness(enemy) < 1){ // not super effective
        moves[i].addPoint(-1);
      } else if(moves[i].getEffectiveness(enemy) == 0){ // immune
        moves[i].addPoint(-3);  
      }
    } 
    // make the pokemon decide which move based on which has the highest point value
    int highestPoints = 0;
    for (int i = 0; i < 4; i++) {
      if(moves[i].getPoints() > highestPoints){
        highestPoints = moves[i].getPoints();
      }
    }

    int[] bestMove = new int[4];
    int bestMoveCounter = 0;
    for (int i = 0; i < 4; i++) {
      if(moves[i].getPoints() == highestPoints){
        bestMove[bestMoveCounter] = i;
        bestMoveCounter++;
      } 
    }

    Move[] finalMove = new Move[bestMoveCounter];
    for (int i = 0; i < bestMoveCounter; i++) {
      finalMove[i] = moves[bestMove[i]];       
    }

    Random random = new Random();

    int randInt = random.nextInt(bestMoveCounter);

    Move chosenMove = finalMove[randInt];
    System.out.printf("%s, uses %s!\n", this.name, chosenMove.getName());
  }
}
