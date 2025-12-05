package h3;

public class Mensch {

    public String name = "";
    public int gebJahr = 0;
    public int alter = 0;

    public void setName(String name) {
        this.name = name;
    }

    public void setGebJahr(int gebJahr) {
        this.gebJahr = gebJahr;
    }

    public void setAlter() {
        int aktuellesJahr = 2025;
        this.alter = aktuellesJahr - this.gebJahr;
    }

    public String getName() {
        return this.name;
    }

    public int getGebJahr() {
        return this.gebJahr;
    }

    public int getAlter() {
        return this.alter;
    }
}
