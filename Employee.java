public class Employee {
    //Attribute
    private String name;
    private String vorname;
    private String geburtsdatum;
    private char geschlecht;
    private int alter;
    private double gewicht;
    private String abteilung;
    private double gehalt;
    private int dienstjahre;
    private String besonderheiten;


    public Employee() {
        dienstjahre = 0;
        gehalt = 1500;
        abteilung = "A38";
    }


    public Employee(String name, String vorname, String geburtsdatum, char geschlecht,
                    int alter, double gewicht, String abteilung, double gehalt,
                    int dienstjahre, String besonderheiten) {

        this.name = name;
        this.vorname = vorname;
        this.geburtsdatum = geburtsdatum;
        this.geschlecht = geschlecht;
        this.alter = alter;
        this.gewicht = gewicht;
        this.abteilung = abteilung;
        this.gehalt = gehalt;
        this.dienstjahre = dienstjahre;
        this.besonderheiten = besonderheiten;
    }


    public void setAbteilung(String neueAbteilung) {
        this.abteilung = neueAbteilung;
    }


    public void printInfo() {
        System.out.println(vorname + " " + name + " (" + abteilung + "), Gehalt: " + gehalt);
    }



    // name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    //  alter
    public int getAlter() {
        return alter;
    }

    public void setAlter(int alter) {
        this.alter = alter;
    }

    // geschlecht
    public char getGeschlecht() {
        return geschlecht;
    }

    public void setGeschlecht(char geschlecht) {
        this.geschlecht = geschlecht;
    }

    //  gehalt
    public double getGehalt() {
        return gehalt;
    }

    public void setGehalt(double gehalt) {
        this.gehalt = gehalt;
    }

    // gewicht
    public double getGewicht() {
        return gewicht;
    }

    public void setGewicht(double gewicht) {
        this.gewicht = gewicht;
    }
}


