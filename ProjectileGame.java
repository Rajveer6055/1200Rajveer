/**
 * Name: Rajveer singh brar
 * Date: July 4, 2026
 * Description: A two-player artillery-style game simulating projectile motion. 
 * Players take turns entering power and angle values to hit each 
 * other's randomized target positions.
 */

import java.util.Scanner;
import java.util.Random;

public class ProjectileGame {

    // Constants for game configurations
    private static final double GRAVITY = 9.81;          // Gravitational acceleration constant (m/s^2)
    private static final double MIN_POWER = 1.0;         // Minimum launch velocity
    private static final double MAX_POWER = 1000.0;      // Maximum launch velocity
    private static final double MIN_ANGLE = 0.0;         // Minimum angle in degrees
    private static final double MAX_ANGLE = 180.0;        // Maximum angle in degrees
    private static final double HIT_THRESHOLD = 1.0;     // Shot is a hit if within < 1 unit
    private static final int MAX_POSITION = 120;         // Max range for player spawn points

    // Shared Scanner instance for console input
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("      WELCOME TO PROJECTILE ARTILLERY     ");
        System.out.println("=========================================\n");

        // Request names for each player
        System.out.print("Enter name for Player 1: ");
        String player1Name = input.nextLine();
        System.out.print("Enter name for Player 2: ");
        String player2Name = input.nextLine();

        // Initialize each player's score to 0
        int player1Score = 0;
        int player2Score = 0;
        String playAgain = "yes";

        // Main program loop using a while loop
        while (!playAgain.equalsIgnoreCase("no")) {
            System.out.println("\n--- Starting a New Match ---");
            
            // Play an individual game round
            int winner = runGame(player1Name, player2Name);

            // Track and increment scores based on winning player number
            if (winner == 1) {
                System.out.println("\nBoom! " + player1Name + " wins this round!");
                player1Score++;
            } else {
                System.out.println("\nBoom! " + player2Name + " wins this round!");
                player2Score++;
            }

            // Display descriptive scoreboard output 
            System.out.println("\n=== CURRENT SCOREBOARD ===");
            System.out.println(player1Name + ": " + player1Score + " wins");
            System.out.println(player2Name + ": " + player2Score + " wins");
            System.out.println("==========================");

            // Allow the user to indicate whether they would like to play another game
            System.out.print("\nWould you like to play another game? (yes/no): ");
            playAgain = input.nextLine().trim();
        }

        System.out.println("\nThank you for playing! Final Score - " 
                + player1Name + ": " + player1Score + " | " 
                + player2Name + ": " + player2Score);
    }


    public static double getPower() {
        double power = 0.0;
        while (true) {
            System.out.print("Enter launch power (" + MIN_POWER + " - " + MAX_POWER + "): ");
            if (input.hasNextDouble()) {
                power = input.nextDouble();
                if (power >= MIN_POWER && power <= MAX_POWER) {
                    input.nextLine(); // Clear newline buffer character
                    return power;
                }
            } else {
                input.next(); // Consume non-numeric invalid token
            }
            System.out.println("Invalid input. Please enter a number within the valid range.");
        }
    }


    public static double getAngle() {
        double angle = 0.0;
        while (true) {
            System.out.print("Enter launch angle in degrees (" + MIN_ANGLE + " - " + MAX_ANGLE + "): ");
            if (input.hasNextDouble()) {
                angle = input.nextDouble();
                if (angle >= MIN_ANGLE && angle <= MAX_ANGLE) {
                    input.nextLine(); // Clear newline buffer character
                    return angle;
                }
            } else {
                input.next(); // Consume non-numeric invalid token
            }
            System.out.println("Invalid input. Please enter an angle within the valid range.");
        }
    }

    public static double getShot(double startingX) {
        double v0 = getPower();
        double thetaDegrees = getAngle();

        // Math.sin and Math.cos strictly require angles in Radians
        double thetaRadians = Math.toRadians(thetaDegrees);

        // Find time (t > 0) when the projectile lands on the ground (y <= 0)
        // Algebraic solution derived from: dy = (v0 * sin(theta)) * t - 0.5 * g * t^2 = 0
        double timeOfFlight = (2.0 * v0 * Math.sin(thetaRadians)) / GRAVITY;

        // Use time (t) to calculate the horizontal landing target coordinate
        // x = (v0 * cos(theta)) * t + startingX
        double landingX = (v0 * Math.cos(thetaRadians)) * timeOfFlight + startingX;

        return landingX;
    }

    public static int runGame(String player1, String player2) {
        Random random = new Random();

        // Initialize positions to random values between 0 and 120
        double p1Position = random.nextInt(MAX_POSITION + 1);
        double p2Position = random.nextInt(MAX_POSITION + 1);

        // Prevent players from spawning exactly on the same coordinate point
        while (Math.abs(p1Position - p2Position) < HIT_THRESHOLD) {
            p2Position = random.nextInt(MAX_POSITION + 1);
        }

        // Output initialization statuses cleanly 
        System.out.println("\nPositions initialized:");
        System.out.println(player1 + " is positioned at X = " + p1Position);
        System.out.println(player2 + " is positioned at X = " + p2Position + "\n");

        // Alternate turns back and forth inside an ongoing loop
        while (true) {
            // Player 1 turn
            System.out.println(">>> " + player1 + "'s Turn <<<");
            double shot1X = getShot(p1Position);
            System.out.printf("The shot landed at X = %.2f\n", shot1X);
            System.out.printf("Distance from target: %.2f units.\n\n", Math.abs(shot1X - p2Position));

            // Check if shot is within < 1 of target's location
            if (Math.abs(shot1X - p2Position) < HIT_THRESHOLD) {
                return 1; // Player 1 wins
            }

            // Player 2 turn
            System.out.println(">>> " + player2 + "'s Turn <<<");
            double shot2X = getShot(p2Position);
            System.out.printf("The shot landed at X = %.2f\n", shot2X);
            System.out.printf("Distance from target: %.2f units.\n\n", Math.abs(shot2X - p1Position));

            // Check if shot is within < 1 of target's location
            if (Math.abs(shot2X - p1Position) < HIT_THRESHOLD) {
                return 2; // Player 2 wins
            }
        }
    }
}