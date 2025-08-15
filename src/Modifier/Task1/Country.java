package Modifier.Task1;

public class Country {
    private String name;
    private int population;
    private double area;
    private String language;

    public Country(String name, int population, double area, String language) {
        this.name = name;
        this.population = population;
        this.area = area;
        this.language = language;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPopulation() {
        return population;
    }

    public void setPopulation(int population) {
        this.population = population;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public static Country findLargestByArea(Country [] countries){
        if (countries == null || countries.length == 0) {
            return null;
        }

        Country largest = countries[0];
        for (int i = 1; i < countries.length; i++) {
            if (countries[i].getArea() > largest.getArea()) {
                largest = countries[i];
            }
        }
        return largest;

    }

    @Override
    public String toString() {
        return
                "Name: " + name + '\n' +
                "Population: " + population + "\n" +
                "Area: " + area + "\n" +
                "Language: " + language ;
    }
}
