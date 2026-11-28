import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class player {
    private String player_id;
    private String player_name;
    private LocalDate date_of_birth;
    private String position;
    private int shirt_number;
    private Double weight;
    private int height;
    private int goal;

    public player() {
    }

    public player(String player_id, String player_name, LocalDate date_of_birth, String position, int shirt_number,
            Double weight, int height, int goal) {
        this.player_id = player_id;
        this.player_name = player_name;
        this.date_of_birth = date_of_birth;
        this.position = position;
        this.shirt_number = shirt_number;
        this.weight = weight;
        this.height = height;
        this.goal = goal;
    }

    public void setidplayer(String player_id) {
        this.player_id = player_id;
    }

    public String getidplayer() {
        return player_id;
    }

    public void setplayername(String player_name) {
        this.player_name = player_name;
    }

    public String getplayername() {
        return player_name;
    }

    public void setdate_of_birth(LocalDate date_of_birth) {
        this.date_of_birth = date_of_birth;
    }

    public LocalDate getdate_of_birth() {
        return date_of_birth;
    }

    public void setposition(String position) {
        this.position = position;
    }

    public String getposition() {
        return position;
    }

    public int getShirt_number() {
        return shirt_number;
    }

    public void setShirt_number(int shirt_number) {
        this.shirt_number = shirt_number;
    }

    public Double getWeight() {
        return weight;
    }

    public void setWeight(Double weight) {
        this.weight = weight;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setGoal(int goal) {
        this.goal = goal;
    }

    public int getGoal() {
        return goal;
    }

    public void hienthithongtin() {
        System.out.println("Player ID: " + player_id);
        System.out.println("Player Name: " + player_name);
        System.out.println("Date of Birth: " + date_of_birth);
        System.out.println("Position: " + position);
        System.out.println("Shirt Number: " + shirt_number);
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Height: " + height + " cm");
        System.out.println("Goals: " + goal);
    }

    public void nhapthongtin(Scanner sc) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.print("Enter player ID: ");
        player_id = sc.nextLine();

        System.out.print("Enter player name: ");
        player_name = sc.nextLine();

        System.out.print("Enter date of birth (dd/MM/yyyy): ");
        date_of_birth = LocalDate.parse(sc.nextLine(), formatter);

        System.out.print("Enter position: ");
        position = sc.nextLine();

        System.out.print("Enter shirt number: ");
        shirt_number = sc.nextInt();

        System.out.print("Enter weight: ");
        weight = sc.nextDouble();

        System.out.print("Enter height (ex 185): ");
        height = sc.nextInt();

        System.out.print("Enter goals: ");
        goal = sc.nextInt();

        sc.nextLine();
    }

    public void updateinfor(Scanner sc) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.print("Enter new player name: ");
        player_name = sc.nextLine();

        System.out.print("Enter new date of birth (dd/MM/yyyy): ");
        date_of_birth = LocalDate.parse(sc.nextLine(), formatter);

        System.out.print("Enter new position: ");
        position = sc.nextLine();

        System.out.print("Enter new shirt number: ");
        shirt_number = sc.nextInt();

        System.out.print("Enter new weight: ");
        weight = sc.nextDouble();

        System.out.print("Enter new height: ");
        height = sc.nextInt();

        System.out.print("Enter new goals: ");
        goal = sc.nextInt();

        sc.nextLine();

        System.out.println("update player thanh cong");
    }
}