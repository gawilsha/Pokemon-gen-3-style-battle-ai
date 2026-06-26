//package com.example;

public class Move {
  private String moveName;
  private int bp;
  private String moveType;
  private String damageType;

  private int point = 0;

  private String[] types = {"nor", "fir", "wat", "ele", "gra", "ice", "fig", "poi", "gro", 
    "fly", "psy", "bug", "roc", "gho", "dra", "dar", "ste", "fai"};

  private double[][] matchups = { {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0.5, 0, 1, 1, 0.5, 1}, 
                                {1, 0.5, 0.5, 1, 2, 2, 1, 1, 1, 1, 1, 2, 0.5, 1, 0.5, 1, 2, 1}, 
                                {1, 2, 0.5, 1, 0.5, 1, 1, 1, 2, 1, 1, 1, 2, 1, 0.5, 1, 1, 1}, 
                                {1, 1, 2, 0.5, 0.5, 1, 1, 1, 0, 2, 1, 1, 1, 1, 0.5, 1, 1, 1}, 
                                {1, 0.5, 2, 1, 0.5, 1, 1, 0.5, 2, 0.5, 1, 0.5, 2, 1, 0.5, 1, 0.5, 1}, 
                                {1, 0.5, 0.5, 1, 2, 0.5, 1, 1, 2, 2, 1, 1, 1, 1, 2, 1, 0.5, 1}, 
                                {2, 1, 1, 1, 1, 2, 1, 0.5, 1, 0.5, 0.5, 0.5, 2, 0, 1, 2, 2, 0.5}, 
                                {1, 1, 1, 1, 2, 1, 1, 0.5, 0.5, 1, 1, 1, 0.5, 0.5, 1, 1, 0, 2}, 
                                {1, 2, 1, 2, 0.5, 1, 1, 2, 1, 0, 1, 0.5, 2, 1, 1, 1, 2, 1}, 
                                {1, 1, 1, 0.5, 2, 1, 2, 1, 1, 1, 1, 2, 0.5, 1, 1, 1, 0.5, 1}, 
                                {1, 1, 1, 1, 1, 1, 2, 2, 1, 1, 0.5, 1, 1, 1, 1, 0, 0.5, 1}, 
                                {1, 0.5, 1, 1, 2, 1, 0.5, 0.5, 1, 0.5, 2, 1, 1, 0.5, 1, 2, 0.5, 0.5}, 
                                {1, 2, 1, 1, 1, 2, 0.5, 1, 0.5, 2, 1, 2, 1, 1, 1, 1, 0.5, 1}, 
                                {0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 1, 1, 2, 1, 0.5, 1, 1}, 
                                {1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 1, 0.5, 0}, 
                                {1, 1, 1, 1, 1, 1, 0.5, 1, 1, 1, 2, 1, 1, 2, 1, 0.5, 1, 0.5}, 
                                {1, 0.5, 0.5, 0.5, 1, 2, 1, 1, 1, 1, 1, 1, 2, 1, 1, 1, 0.5, 2}, 
                                {1, 0.5, 1, 1, 1, 1, 2, 0.5, 1, 1, 1, 1, 1, 1, 2, 2, 0.5, 1}
                              };

  Move(String moveName, int bp, String moveType, String damageType){
    this.moveName = moveName;
    this.bp = bp;
    this.moveType = moveType;
    this.damageType = damageType;
  }

  public void addPoint(int add){
    point += add;
  }

  public void subPoint(int sub){
    point -= sub;
  }
  
  public String getName(){
    return moveName;
  }
  
  public String getDamageType(){
    return damageType;
  }

  public int getBp(){
    return bp;
  }

  public double getEffectiveness(Pokemon pkmn){
    int index1 = 0; // index of move type
    int index2 = 0; // index of pokemon first type
    int index3 = 0; // index of pokemon second type
    if(pkmn.getType2() == "null"){
      for (int i = 0; i < types.length; i++) {
        if(moveType.equals(types[i])){
          index1 = i;
        } else if(pkmn.getType1().equals(types[i])){
          index2 = i;
        }
      }
      return matchups[index1][index2];
    } else{
      for (int i = 0; i < types.length; i++) {
        if(moveType.equals(types[i])){
          index1 = i;
        }  
        if(pkmn.getType1().equals(types[i])){
          index2 = i;
        } 
        if(pkmn.getType2().equals(types[i])){
          index3 = i; 
        }
      }
      return matchups[index1][index2] * matchups[index1][index3];
    }
  }
  public int getPoints(){
    return this.point;
  }
}
