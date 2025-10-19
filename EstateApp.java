package andre.estateapp;

import java.util.Scanner;



abstract class Area {
    protected String name;
    protected int occupants;
    protected boolean[] lights = new boolean[3];

    public Area(String name) {
        this.name = name;
        this.occupants = 0;
    }

    public void addOccupants(int n) {
        occupants += n;
    }

    public void removeOccupants(int n) {
        occupants = Math.max(0, occupants - n);
    }

    public void switchLightOn(int lightNum) {
        if (lightNum >= 1 && lightNum <= 3) lights[lightNum - 1] = true;
    }

    public void switchLightOff(int lightNum) {
        if (lightNum >= 1 && lightNum <= 3) lights[lightNum - 1] = false;
    }

    public void reportStatus() {
        System.out.println("Area: " + name);
        System.out.println("Occupants: " + occupants);
        System.out.print("Lights: ");
        for (int i = 0; i < 3; i++) {
            System.out.print("Light " + (i + 1) + ": " + (lights[i] ? "ON " : "OFF "));
        }
        System.out.println();
    }
}

class GymArea extends Area {
    public GymArea() {
        super("Gym");
    }
}

class SwimmingArea extends Area {
    public SwimmingArea() {
        super("Swimming");
    }
}


public class EstateApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Area gym = new GymArea();
        Area pool = new SwimmingArea();
        Area activeArea = gym;

        while (true) {
            System.out.println("\nMenu: S, W, X, Y, Z, R, Q");
            String command = scanner.nextLine().toUpperCase();

            switch (command) {
                case "S":
                    System.out.print("Select area (G/P): ");
                    String area = scanner.nextLine().toUpperCase();
                    activeArea = area.equals("G") ? gym : pool;
                    break;
                case "W":
                    int add = promptInt(scanner, "Add occupants: ");
                    activeArea.addOccupants(add);
                    break;
                case "X":
                    int remove = promptInt(scanner, "Remove occupants: ");
                    activeArea.removeOccupants(remove);
                    break;
                case "Y":
                    int lightOn = promptLight(scanner, "Switch ON light (1-3): ");
                    activeArea.switchLightOn(lightOn);
                    break;
                case "Z":
                    int lightOff = promptLight(scanner, "Switch OFF light (1-3): ");
                    activeArea.switchLightOff(lightOff);
                    break;
                case "R":
                    activeArea.reportStatus();
                    break;
                case "Q":
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Invalid command.");
            }
        }
    }

    private static int promptInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter an integer.");
            }
        }
    }

    private static int promptLight(Scanner scanner, String message) {
        while (true) {
            int num = promptInt(scanner, message);
            if (num >= 1 && num <= 3) return num;
            System.out.println("Invalid light number. Must be 1–3.");
        }
    }
}
