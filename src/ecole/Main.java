package ecole;

public class Main {
    public static void main(String[] args) {
        Etudiant e1 = new Etudiant("Ben Ali", "Sami", "sami@mail.com", "E001");
        e1.ajouterNote(14);
        e1.ajouterNote(16);

        Etudiant e2 = new Etudiant("Trabelsi", "Aya", "aya@mail.com", "E002");
        e2.ajouterNote(12);
        e2.ajouterNote(18);

        Personne[] personnes = {
            e1,
            e2,
            new Enseignant("Gharbi", "Karim", "karim@mail.com", "Java", 120),
            new Enseignant("Mejri", "Salma", "salma@mail.com", "Bases de données", 90)
        };

        for (Personne p : personnes) {
            p.afficherInfos();
            System.out.println("------------------");
        }
    }
}