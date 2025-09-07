import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Age of Villagers (AoV)!");
        System.out.println("Choose your village combination:");
        System.out.println("1: Brick House + Mango Tree + Swimming Pool");
        System.out.println("2: Mud House + Banana Tree + Pond");
        System.out.print("Enter 1 or 2: ");

        int choice = scanner.nextInt();
        Village village = VillageFactory.createVillage(choice);

        if (village != null) {
            village.show("");
        } else {
            System.out.println("Invalid choice. Please try again.");
        }

        scanner.close();
    }
}
