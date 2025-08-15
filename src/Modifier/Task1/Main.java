package Modifier.Task1;

public class Main {
    public static void main(String[] args) {
        Country c1 = new Country("Kyrgyzstan",7000000,199.900,"kyrgyz");
        Country c2 = new Country("Turkey",85500000,783.562,"Turkish");
        Country c3 = new Country("America",34010000, 9.372610,"English");

        System.out.println("~~~~~~~Country~~~~~");
        System.out.println(c1);
        System.out.println("~~~~~~~Country~~~~~");
        System.out.println(c2);
        System.out.println("~~~~~~~Country~~~~~");
        System.out.println(c3);
        System.out.println("~~~~~~~Country MAX Area~~~~~");
        Country[] countries = {c1, c2, c3};
        Country largest = Country.findLargestByArea(countries);
        if (largest != null) {
            System.out.println("Аrea largest country: " + largest.getName());
            System.out.println("Аrea: " + largest.getArea() + " км²");
        }


    }
}