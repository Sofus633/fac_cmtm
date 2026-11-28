
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

// // On peut importer les packages en entier

// import java.io.*;
// import java.nio.file.*;
// import java.util.*;

public class AppFichiers {
    public static void main(String[] args) throws IOException {
        // ==============================================================================================================
        // // Lecture/écriture version moderne, avec Path et Files
        // // Lecture

        // // Chemins vers les fichiers
        // var pathIn = Path.of("./fichier_in.txt");
        // var pathOut = Path.of("./fichier_out.txt");

        // // Lecture de tout le fichier, c'est ok pour les petits fichiers
        // String content = Files.readString(pathIn);
        // System.out.println(content);

        // // Lecture ligne par ligne, plus efficace pour les gros fichiers
        // List<String> lines = Files.readAllLines(pathIn);
        // IO.println(lines.get(0));
        // for (String line : lines) {
        // System.out.println(line);
        // }

        // System.out.println(lines.get(2));

        // // Ecriture ligne par ligne
        // List<String> linesToWrite = new ArrayList<String>();
        // linesToWrite.add("Bonjour");
        // linesToWrite.add("Test \n test test");
        // Files.write(pathOut, linesToWrite);

        // ==============================================================================================================
        // // Lecture/écriture caractère par caractère, avec FileReader et FileWriter
        // (character streams)
        // // Exemple de copie de fichier caractère par caractère

        // FileReader in = null;
        // FileWriter out = null;

        // in = new FileReader("fichier_in.txt");
        // out = new FileWriter("fichier_out.txt");

        // int c;

        // c = in.read();
        // IO.println((char) c);

        // c = in.read();
        // IO.println((char) c);

        // c = in.read();
        // IO.println((char) c);

        // c = in.read();
        // IO.println(c);

        // while ((c = in.read()) != -1) {
        // // IO.println(c);
        // // IO.print((char) c);
        // // char l = (char) c;
        // // IO.print(l);
        // out.write(c);
        // }

        // c = in.read();
        // char l = (char) c;
        // System.out.println(l);

        // c = in.read();
        // l = (char) c;
        // System.out.println(l);

        // if (in != null) {
        // in.close();
        // }
        // if (out != null) {
        // out.close();
        // }

        // ==============================================================================================================
        // // Lecture/écriture octet par octet, avec FileInputStream et FileOutputStream
        // (byte streams)
        // // NB: FileReader et FileWrite utilisent FileInputStream et FileOutputStream
        // // NB 2: si on manipule des fichiers texte, on preferera les character
        // streams
        // // Exemple de copie de fichier octet par octet

        // FileInputStream in = null;
        // FileOutputStream out = null;

        // in = new FileInputStream("fichier_in.txt");
        // out = new FileOutputStream("fichier_out.txt");

        // int c;
        // while ((c = in.read()) != -1) {
        // // IO.println(c);
        // out.write(c);
        // }
        // if (in != null) {
        // in.close();
        // }
        // if (out != null) {
        // out.close();
        // }

        // Remarque : pour
        // FileReader et FileWriter
        // et
        // FileInputStream et FileOutputStream
        // chaque lecture/ecriture se fait directement sur le disque, c'est donc très
        // lent en faisant caractère par caractère...
        // on peut utiliser des "buffers" (des tableaux internes) pour grouper les
        // opérations sur disque
        //
        // RAM Latency: ~100 nanoseconds.
        // SSD Latency: ~10,000–100,000 nanoseconds.

        // ==============================================================================================================
        // // Lecture/écriture, avec Path ou Paths et BufferedReader/BufferedWriter
        // // (character streams)
        // // Les classes BufferedReader et BufferedWriter sont plus anciennes que Files
        // // et Path, on prefera utiliser ces dernières
        // // Les classes BufferedReader et BufferedWriter sont des wrappers
        // //(enveloppes) pour les classes FileReader et FileWriter
        // // (elles rendent la lecture/ecriture plus pratique en permettant la
        // // manipulation de lignes entières)

        // // Ouverture d'un fichier
        // // version la plus ancienne
        // Path in = Paths.get("fichier_in.txt");
        // // ou
        // // version la plus récente
        // Path in = Path.of("fichier_in.txt");

        // // Lecture de caracteres et de lignes avec BufferedReader
        // BufferedReader reader = Files.newBufferedReader(in);
        // int c = reader.read();
        // System.out.println((char) c);
        // c = reader.read();
        // System.out.println((char) c);
        // String s = reader.readLine();
        // System.out.println(s);
        // s = reader.readLine();
        // System.out.println(s);
        // reader.close();

        // // Lecture de tout le fichier
        // String contenu = "";
        // String line;
        // while ((line = reader.readLine()) != null) {
        // contenu = contenu + line + "\n";
        // }
        // System.out.println(contenu);
        // reader.close();

        // // Creation/ouverture d'un fichier
        // Path out = Path.of("fichier_out2.txt");
        // // // Ecriture avec BufferedWriter
        // BufferedWriter writer = Files.newBufferedWriter(out);
        // writer.write("Voici quelques");
        // writer.write(" mots.\n");
        // writer.write("Voici quelques");
        // writer.write(" lignes.\n");
        // writer.close();

        // ==============================================================================================================
        // // Lorsqu'on veut récupérer autre chose que les lignes d'un fichier, on
        // // peut utiliser un scanner pour analyser le fichier
        // // par ex:
        // // - répérer les mots d'un fichier
        // // - récupérer les nombres entiers d'un fichier
        // // - on peut donc s'en servir pour lire un fichier, mais si c'est juste pour
        // // lire (récuperer les lignes), on préferera une autre méhtode

        // // Exemple : récuperer les nombres d'un fichier
        // Path file = Path.of("fichier_nombres.txt");
        // Scanner scanner = new Scanner(file);
        // while (scanner.hasNextInt()) {
        // int i = scanner.nextInt();
        // System.out.println(i);
        // // i = scanner.nextInt();
        // // System.out.println(i);
        // // i = scanner.nextInt();
        // // System.out.println(i);
        // // float j = scanner.nextFloat();
        // // System.out.println(j);
        // }
        // scanner.close();

        // // Exemple : pour mélange de nombres et mots:

        // ArrayList<Integer> ls = new ArrayList<Integer>();
        // int i;

        // Path file2 = Path.of("fichier_nombres_et_mots.txt");
        // Scanner scanner2 = new Scanner(file2);
        // while (scanner2.hasNext()) {
        // if (scanner2.hasNextInt()) {
        // i = scanner2.nextInt();
        // System.out.println(i + "\t\t INT FOUND!");
        // ls.add(i);
        // } else {
        // System.out.println(scanner2.next() + "\t\t");
        // }
        // }
        // scanner2.close();

        // IO.println(ls);

        // ==============================================================================================================

    }

}
