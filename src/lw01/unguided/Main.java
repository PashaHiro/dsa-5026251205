import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(new File("plants.txt"));

        int n = input.nextInt();
        Plant[] plants = new Plant[n];
        int[] daysList = new int[n];

        for (int i = 0; i < n; i++) {
            String plantType = input.next();
            String name = input.next();
            int days = input.nextInt();

            if (plantType.equals("FERN")) {
                plants[i] = new Fern(name);
            } else if (plantType.equals("CACTUS")) {
                plants[i] = new Cactus(name);
            }
            daysList[i] = days;
        }

        for (int i = 0; i < n; i++) {
            System.out.println(plants[i].summary() + " | " + plants[i].waterForDays(daysList[i]) + " ml/" + daysList[i] + " days");
        }

        input.close();
    }
}