public class Main {
    public static void main(String[] args) {
        // Drei Mitarbeiter mit eigenen Werten erstellen
        Employee e1 = new Employee("Meier", "Anna", "01.01.2000", 'w', 25, 60.5, "A12", 1800, 2, "Teilzeit");
        Employee e2 = new Employee("Schulz", "Tim", "02.02.1999", 'm', 26, 75.0, "A13", 1700, 1, "Azubi");
        Employee e3 = new Employee("Müller", "Lisa", "03.03.2001", 'w', 24, 62.0, "A14", 1600, 0, "Neu im Team");
        Employee e4;

        // e4 zeigt auf dasselbe Objekt wie e1
        e4 = e1;

        // Abteilungen ändern
        e1.setAbteilung("C64");
        e2.setAbteilung("C64");

        // Ausgaben
        System.out.println("----- Abteilungen -----");
        e1.printInfo();
        e2.printInfo();
        e3.printInfo();
        e4.printInfo();
    }
}
