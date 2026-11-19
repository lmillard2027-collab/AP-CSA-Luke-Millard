/*
- Project: Plants vs. Zombies Lane Defense
- Author: lmillard2027
- Description: A fast-paced 1-lane Plants vs. Zombies game using 3 classes,
-              ArrayLists, loops, conditionals, Random, and input validation.
 */
package javaapplication19;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

// ============================================================================
// CLASS 1: MAIN GAME CLASS
// ============================================================================
public class JavaApplication19 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        // ArrayLists to hold our Plant and Zombie objects (Lesson 4.4)
        ArrayList<Plant> plants = new ArrayList<Plant>();
        ArrayList<Zombie> zombies = new ArrayList<Zombie>();

        // Game state variables (Lesson 2.2)
        int sun = 100;
        int wave = 1;
        boolean gameOver = false;

        // 1. PRINT INSTRUCTIONS ONCE AT THE START
        System.out.println("=== PLANTS VS. ZOMBIES: LANE DEFENSE ===");
        System.out.println("Stop 3 waves of Zombies (Z) from reaching Tile 0! Place Peashooters to kill zombies or wall-nuts to shield from them. You lose the game if they reach the last tile (+25 Sun/turn)");
        System.out.println("[P] Peashooter: 50 Sun (30 DMG) | [W] Wall-nut: 35 Sun (120 HP)");
        System.out.println("Controls: [0] Skip | [1] Peashooter | [2] Wall-nut (e.g. '1 2')\n");

        // Spawn Wave 1 Zombie at tile 7
        zombies.add(new Zombie("Zombie", 7, 90, 1));

        // 2. MAIN GAME LOOP (Lesson 4.3: While Loop)
        while (!gameOver) {

            // Compact 3-line HUD & Board Display (Lesson 3.5: printf)
            System.out.printf("W:%d/3 | Sun:%d | Front Zombie HP:%d%n",
                    wave, sun, zombies.get(0).getHealth());
            System.out.println("0 1 2 3 4 5 6 7");

            for (int i = 0; i < 8; i++) {
                String spot = ".";
                for (int p = 0; p < plants.size(); p++) {
                    if (plants.get(p).getPosition() == i) {
                        spot = plants.get(p).getSymbol();
                    }
                }
                for (int z = 0; z < zombies.size(); z++) {
                    if (zombies.get(z).getPosition() == i) {
                        spot = "Z";
                    }
                }
                System.out.print(spot + " ");
            }
            System.out.println();

            // 3. PLAYER TURN & INPUT VALIDATION (Lesson 4.2, 4.3)
            boolean validTurn = false;
            while (!validTurn) {
                System.out.print("Action (0=Skip, 1=Pea, 2=Wall): ");

                if (!input.hasNextInt()) {
                    input.next();
                    System.out.println("Invalid number. Try again.");
                } else {
                    int choice = input.nextInt();

                    if (choice == 0) {
                        validTurn = true;
                    } else if (choice == 1) {
                        if (sun >= 50) {
                            System.out.print("Tile (0-6): ");
                            if (input.hasNextInt()) {
                                int pos = input.nextInt();
                                if (pos >= 0 && pos <= 6) {
                                    boolean occupied = false;
                                    for (int p = 0; p < plants.size(); p++) {
                                        if (plants.get(p).getPosition() == pos) occupied = true;
                                    }
                                    for (int z = 0; z < zombies.size(); z++) {
                                        if (zombies.get(z).getPosition() == pos) occupied = true;
                                    }

                                    if (occupied) {
                                        System.out.println("Tile occupied!");
                                    } else {
                                        plants.add(new Plant("Peashooter", "P", pos, 40, 30));
                                        sun = sun - 50;
                                        validTurn = true;
                                    }
                                } else {
                                    System.out.println("Enter 0-6.");
                                }
                            } else {
                                input.next();
                                System.out.println("Invalid tile.");
                            }
                        } else {
                            System.out.println("Need 50 Sun!");
                        }
                    } else if (choice == 2) {
                        if (sun >= 35) {
                            System.out.print("Tile (0-6): ");
                            if (input.hasNextInt()) {
                                int pos = input.nextInt();
                                if (pos >= 0 && pos <= 6) {
                                    boolean occupied = false;
                                    for (int p = 0; p < plants.size(); p++) {
                                        if (plants.get(p).getPosition() == pos) occupied = true;
                                    }
                                    for (int z = 0; z < zombies.size(); z++) {
                                        if (zombies.get(z).getPosition() == pos) occupied = true;
                                    }

                                    if (occupied) {
                                        System.out.println("Tile occupied!");
                                    } else {
                                        plants.add(new Plant("Wall-nut", "W", pos, 120, 0));
                                        sun = sun - 35;
                                        validTurn = true;
                                    }
                                } else {
                                    System.out.println("Enter 0-6.");
                                }
                            } else {
                                input.next();
                                System.out.println("Invalid tile.");
                            }
                        } else {
                            System.out.println("Need 35 Sun!");
                        }
                    } else {
                        System.out.println("Enter 0, 1, or 2.");
                    }
                }
            }
            System.out.println();

            // 4. PLANTS ATTACK ZOMBIES (Silent calculation)
            for (int p = 0; p < plants.size(); p++) {
                Plant currentPlant = plants.get(p);
                if (currentPlant.getDamage() > 0 && zombies.size() > 0) {
                    Zombie target = zombies.get(0);
                    if (target.getPosition() >= currentPlant.getPosition()) {
                        target.takeDamage(currentPlant.getDamage());
                        if (target.getHealth() <= 0) {
                            zombies.remove(0);
                        }
                    }
                }
            }

            // 5. CHECK IF WAVE IS CLEARED OR ADVANCE ZOMBIES
            if (zombies.size() == 0) {
                if (wave < 3) {
                    wave++;
                    sun = sun + 25;
                    System.out.println("*** WAVE " + wave + " STARTING! (+25 Bonus Sun) ***\n");

                    if (wave == 2) {
                        zombies.add(new Zombie("Conehead Zombie", 7, 120, 1));
                    } else if (wave == 3) {
                        int randomPos = rand.nextInt(2) + 6; // Picks 6 or 7
                        zombies.add(new Zombie("Runner Zombie", randomPos, 90, 2));
                        zombies.add(new Zombie("Bucket Zombie", 7, 120, 1));
                    }
                } else {
                    System.out.println("VICTORY! You survived all 3 waves!");
                    gameOver = true;
                }
            } else {
                // 6. ZOMBIES MOVE OR EAT PLANTS (Silent calculation)
                for (int z = 0; z < zombies.size() && !gameOver; z++) {
                    Zombie currentZombie = zombies.get(z);
                    boolean atePlant = false;

                    for (int step = 0; step < currentZombie.getSpeed() && !atePlant && !gameOver; step++) {
                        for (int p = 0; p < plants.size() && !atePlant; p++) {
                            Plant currentPlant = plants.get(p);
                            if (currentPlant.getPosition() == currentZombie.getPosition() - 1) {
                                currentPlant.takeDamage(25);
                                if (currentPlant.getHealth() <= 0) {
                                    plants.remove(p);
                                }
                                atePlant = true;
                            }
                        }

                        if (!atePlant) {
                            currentZombie.moveForward();
                            if (currentZombie.getPosition() <= 0) {
                                System.out.println("GAME OVER! A zombie reached your house!");
                                gameOver = true;
                            }
                        }
                    }
                }

                if (!gameOver) {
                    sun = sun + 25;
                }
            }
        }

        input.close();
    }
}


// CLASS 2: PLANT CLASS

class Plant {
    private String name;
    private String symbol;
    private int position;
    private int health;
    private int damage;

    public Plant(String pName, String pSymbol, int pPos, int pHealth, int pDamage) {
        name = pName;
        symbol = pSymbol;
        position = pPos;
        health = pHealth;
        damage = pDamage;
    }

    public String getName() { return name; }
    public String getSymbol() { return symbol; }
    public int getPosition() { return position; }
    public int getHealth() { return health; }
    public int getDamage() { return damage; }

    public void takeDamage(int amount) {
        health = health - amount;
    }
}


// CLASS 3: ZOMBIE CLASS

class Zombie {
    private String name;
    private int position;
    private int health;
    private int speed;

    public Zombie(String zName, int zPos, int zHealth, int zSpeed) {
        name = zName;
        position = zPos;
        health = zHealth;
        speed = zSpeed;
    }

    public String getName() { return name; }
    public int getPosition() { return position; }
    public int getHealth() { return health; }
    public int getSpeed() { return speed; }

    public void moveForward() {
        position = position - 1;
    }

    public void takeDamage(int amount) {
        health = health - amount;
    }
}