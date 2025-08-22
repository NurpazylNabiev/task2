import env.Cow;
import env.Farm;
import env.Horse;
import env.Sheep;

public class Main {
    public static void main(String[] args) {
        Sheep[] sheep1 = {
                new Sheep(40, 2, "Female", "Dolly"),
                new Sheep(45, 3, "Male", "Shaun"),
                new Sheep(42, 4, "Female", "Lala")
                };
        Cow[] cows1 = {
                new Cow(200, 4, "Female", "Bessie"),
                new Cow(220, 5, "Male", "Max"),
                new Cow(210, 3, "Female", "Molly"),
                new Cow(230, 6, "Female", "Lily"),
                new Cow(240, 7, "Male", "Rocky")
                };
        Horse[] horses1 = {
                new Horse(300, 5, "Black", "Male", "Spirit"),
                new Horse(320, 6, "White", "Female", "Star")
                };
        Farm farm1 = new Farm("Bishkek", cows1, horses1, sheep1, "Aibek");
                Sheep[] sheep2 = {
                        new Sheep(50, 3, "Female", "Koko")
                };
                Cow[] cows2 = {
                        new Cow(210, 4, "Female", "Bela")
                };
                Horse[] horses2 = {
                        new Horse(350, 7, "Brown", "Male", "Flash")
                };
                Farm farm2 = new Farm("Osh", cows2, horses2, sheep2, "Nurbolot");
                System.out.println(farm1);
                System.out.println("------------------------------------------------");
                System.out.println(farm2);
            }
        }

