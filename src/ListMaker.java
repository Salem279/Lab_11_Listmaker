import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        boolean done = false;

        while (!done) {
            displayList(list);

            String cmd = SafeInput.getRegExString(
                    in,
                    "Choose A-add, D-delete, I-insert, P-print, Q-quit",
                    "[AaDdIiPpQq]"
            ).toUpperCase();

            switch (cmd) {
                case "A":
                    addItem(in, list);
                    break;
                case "D":
                    deleteItem(in, list);
                    break;
                case "I":
                    insertItem(in, list);
                    break;
                case "P":
                    printNumberedList(list);
                    break;
                case "Q":
                    done = SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
                    break;
            }
        }

        System.out.println("Goodbye.");
        in.close();
    }

    private static void displayList(ArrayList<String> list) {
        System.out.println("\nCurrent List:");
        if (list.isEmpty()) {
            System.out.println("[empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }
        System.out.println();
    }

    private static void printNumberedList(ArrayList<String> list) {
        System.out.println("\nList Contents:");
        if (list.isEmpty()) {
            System.out.println("[empty]");
        } else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }
        System.out.println();
    }

    private static void addItem(Scanner in, ArrayList<String> list) {
        System.out.print("Enter item to add: ");
        String item = in.nextLine();
        list.add(item);
        System.out.println("Item added.");
    }

    private static void deleteItem(Scanner in, ArrayList<String> list) {
        if (list.isEmpty()) {
            System.out.println("List is empty. Nothing to delete.");
            return;
        }

        printNumberedList(list);
        int itemNum = SafeInput.getRangedInt(in, "Enter item number to delete", 1, list.size());
        list.remove(itemNum - 1);
        System.out.println("Item deleted.");
    }

    private static void insertItem(Scanner in, ArrayList<String> list) {
        int location = SafeInput.getRangedInt(in, "Enter position to insert item", 1, list.size() + 1);

        System.out.print("Enter item to insert: ");
        String item = in.nextLine();

        list.add(location - 1, item);
        System.out.println("Item inserted.");
    }
}