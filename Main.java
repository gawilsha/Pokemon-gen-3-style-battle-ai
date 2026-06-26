//package com.example;

/**
 * Hello world!
 *
 */
public class Main 
{
    public static void main( String[] args )
    {
    Pokemon garchomp = new Pokemon("Garchomp", 108, 130, 95, 80, 85, 102, "dra", "gro");
    garchomp.setMove("Earthquake", 100, "gro", "phy");
    garchomp.setMove("Outrage", 120, "dra", "phy"); 
    garchomp.setMove("Flamethrower", 80, "fir", "spe");
    garchomp.setMove("Swordsdance", 0, "nor", "none");
    
    Pokemon scizor = new Pokemon("Scizor", 70, 130, 100, 55, 80, 65, "bug", "ste");

    garchomp.attack(scizor);
    }
}
