import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

void main() {
    IO.println("=== Exercice 2 : traiter les refus ===");
    essaisDocument();
    IO.println("\n=== Exercice 2.3 : portée du traitement ===");
    comparerBoucles();
    IO.println("\n=== Exercice 3 : cohérence des emprunts ===");
    essaisAdherent();
    IO.println("\n=== Exercice 4 : analyser des lignes ===");
    essaisAnalyse();
    IO.println("\n=== Exercice 5 : chargement strict ===");
    essaisChargement();
    IO.println("\n=== Exercice 5.3 : emprunter le catalogue ===");
    chargerEtEmprunter(Path.of("catalogue-valide.txt"));
    IO.println("\n=== Exercice 6 : chargement avec bilan ===");
    essaisBilan();
}

void tenterEmprunt(Document document) {
    try {
        document.emprunter();
        IO.println("Emprunt effectué : " + document.titre());
    } catch (DocumentIndisponibleException e) {
        IO.println("Document déjà emprunté : " + document.titre());
    }
}

void essaisDocument() {
    var document = new Document("L001", "Dune");
    tenterEmprunt(document);
    tenterEmprunt(document);
    IO.println("Le programme continue.");
    document.rendre();
    tenterEmprunt(document);
}

List<Document> troisDocuments() {
    var premier = new Document("L001", "Dune");
    premier.emprunter();
    return List.of(premier, new Document("L002", "Le Hobbit"),
            new Document("L003", "Fondation"));
}

void comparerBoucles() {
    // Objets distincts : la version B ne réutilise pas l'état laissé par A.
    var documentsA = troisDocuments();
    boucleA(documentsA);
    IO.println("A : " + compterEmpruntes(documentsA) + " document emprunté au total");
    var documentsB = troisDocuments();
    boucleB(documentsB);
    IO.println("B : " + compterEmpruntes(documentsB) + " documents empruntés au total");
}

void boucleA(List<Document> documents) {
    try {
        for (var document : documents) {
            document.emprunter();
        }
    } catch (DocumentIndisponibleException e) {
        IO.println("Une tentative a échoué");
    }
}

void boucleB(List<Document> documents) {
    for (var document : documents) {
        try {
            document.emprunter();
        } catch (DocumentIndisponibleException e) {
            IO.println("Une tentative a échoué");
        }
    }
}

int compterEmpruntes(List<Document> documents) {
    int nombre = 0;
    for (var document : documents) {
        if (document.estEmprunte()) {
            nombre++;
        }
    }
    return nombre;
}

void tenterEmprunt(Adherent adherent, Document document) {
    try {
        adherent.emprunter(document);
        IO.println("Emprunt effectué : " + document.titre());
    } catch (LimiteEmpruntsException e) {
        IO.println("Limite d'emprunts atteinte");
    } catch (DocumentIndisponibleException e) {
        IO.println(e.getMessage());
    } catch (IllegalArgumentException e) {
        IO.println("Emprunt invalide : " + e.getMessage());
    }
}

void essaisAdherent() {
    var adherent = new Adherent("Alice");
    tenterEmprunt(adherent, new Document("L001", "Dune"));
    tenterEmprunt(adherent, new Document("L002", "Le Hobbit"));
    tenterEmprunt(adherent, new Document("L003", "Fondation"));
    var quatrieme = new Document("L004", "Les Fourmis");
    tenterEmprunt(adherent, quatrieme);
    IO.println("Nombre d'emprunts : " + adherent.nombreEmprunts());
    IO.println("Quatrième disponible : " + !quatrieme.estEmprunte());
    var autre = new Adherent("Bob");
    var indisponible = new Document("L005", "1984");
    indisponible.emprunter();
    tenterEmprunt(autre, indisponible);
    tenterEmprunt(autre, null);
    IO.println("Nombre d'emprunts de Bob : " + autre.nombreEmprunts());
}

void essaisAnalyse() {
    var lignes = List.of("L001;Dune", " L002 ; Le Hobbit ", "L003;",
            ";Fondation", "ligne incorrecte", "L004;Les;Fourmis");
    int numero = 1;
    for (var ligne : lignes) {
        try {
            afficherDocument(Catalogue.analyserLigne(ligne, numero));
        } catch (FormatCatalogueException e) {
            IO.println(e.getMessage());
        }
        numero++;
    }
}

void afficherDocument(Document document) {
    IO.println(document.reference() + " - " + document.titre());
}

void afficherDocuments(List<Document> documents) {
    IO.println(documents.size() + " documents chargés");
    for (var document : documents) {
        afficherDocument(document);
    }
}

void essaisChargement() {
    for (var nom : List.of("catalogue-valide.txt", "catalogue-erreurs.txt",
            "catalogue-vide.txt", "fichier-inexistant.txt")) {
        IO.println("-- " + nom);
        afficherCatalogue(Path.of(nom));
    }
}

void afficherCatalogue(Path chemin) {
    try {
        afficherDocuments(Catalogue.charger(chemin));
    } catch (IOException e) {
        IO.println("Lecture impossible");
    } catch (FormatCatalogueException e) {
        IO.println(e.getMessage());
    }
}

void chargerEtEmprunter(Path chemin) {
    try {
        var documents = Catalogue.charger(chemin);
        var adherent = new Adherent("Alice");
        for (var document : documents) {
            tenterEmprunt(adherent, document);
        }
        IO.println("Nombre final d'emprunts : " + adherent.nombreEmprunts());
        for (var document : documents) {
            IO.println(document.titre() + " : emprunté = " + document.estEmprunte());
        }
    } catch (IOException e) {
        IO.println("Lecture impossible");
    } catch (FormatCatalogueException e) {
        IO.println(e.getMessage());
    }
}

void essaisBilan() {
    for (var nom : List.of("catalogue-erreurs.txt", "catalogue-vide.txt",
            "fichier-inexistant.txt")) {
        IO.println("-- " + nom);
        afficherBilan(Path.of(nom));
    }
}

void afficherBilan(Path chemin) {
    try {
        var bilan = Catalogue.chargerAvecBilan(chemin);
        afficherDocuments(bilan.documents());
        IO.println(bilan.erreurs().size() + " lignes rejetées");
        for (var erreur : bilan.erreurs()) {
            IO.println(erreur);
        }
    } catch (IOException e) {
        IO.println("Lecture impossible");
    }
}
