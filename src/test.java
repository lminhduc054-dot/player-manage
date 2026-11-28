import java.util.Scanner;
import java.util.ArrayList;

public class test {
    public static void add(ArrayList<player> list, Scanner sc) {
        System.out.println("nhap so luong can add");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin cau thu thu: " + (i + 1));
            player p = new player();
            p.nhapthongtin(sc);
            list.add(p);
        }
    }

    public static void showlist(ArrayList<player> list) {
        if (list.isEmpty())
            System.out.println("Danh sach rong!");
        else {
            System.out.println("Danh sach player");
            for (int i = 0; i < list.size(); i++) {
                System.out.println("Player" + (i + 1));
                list.get(i).hienthithongtin();
            }
        }
    }

    public static int findplayerbyid(ArrayList<player> list, String id) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getidplayer().equalsIgnoreCase(id)) {
                return 1;
            }
        }
        return 0;
    }

    public static void updatePlayer(ArrayList<player> list, String id) {
        Scanner sc = new Scanner(System.in);
        if (findplayerbyid(list, id) == 1)
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).getidplayer().equalsIgnoreCase(id)) {
                    list.get(i).updateinfor(sc);
                    System.out.println("Update thanh cong!");
                    break;
                }
            }
        else
            System.out.println("Khong co player nay trong list");
    }

    public static void deleteplayer(ArrayList<player> list, String id) {
        if (findplayerbyid(list, id) == 1)
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).getidplayer().equalsIgnoreCase(id)) {
                    list.remove(i);
                    System.out.println("Delete thanh cong!");
                    break;
                }
            }
        else
            System.out.println("Khong co player nay trong danh sach");
    }

    public static int totalgoal(ArrayList<player> list, int n) {
        if (n == 0)
            return 0;
        return list.get(n - 1).getGoal() + totalgoal(list, n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<player> list = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n\nMANAGE PLAYER: ");
            System.out.println("1. Add player");
            System.out.println("2. Show player list");
            System.out.println("3. Find player by ID");
            System.out.println("4. Update player");
            System.out.println("5. Delete player");
            System.out.println("6. Total goals");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    add(list, sc);
                    break;

                case 2:
                    if (list.isEmpty())
                        System.out.println("No player added");
                    else
                        showlist(list);
                    break;
                case 3:
                    System.out.print("Enter player ID: ");
                    String idFind = sc.nextLine();

                    if (findplayerbyid(list, idFind) == 1)
                        System.out.println("Player found!");
                    else
                        System.out.println("Player not found!");

                    break;

                case 4:
                    System.out.print("Nhap ID can update: ");
                    String id = sc.nextLine();

                    updatePlayer(list, id);
                    break;

                case 5:
                    System.out.print("Enter player ID to delete: ");
                    String idDelete = sc.nextLine();
                    deleteplayer(list, idDelete);
                    break;

                case 6:
                    System.out.println("Show total goals: " + totalgoal(list, list.size()));
                    break;

                case 0:
                    System.out.println("Exit program!");
                    break;

                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        } while (choice != 0);
        sc.close();
    }
}
