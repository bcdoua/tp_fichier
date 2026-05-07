package tp;

import java.io.IOException;
import static java.lang.System.*;
import java.nio.file.*;
import java.util.Date;

/* Exercice 2 - Methode 2 : NIO DirectoryStream avec filtre de classe */
public class Main4 {
    public static void main(String[] args) throws IOException {
        out.println("=== Exercice 2 - Methode 2 : NIO DirectoryStream avec Filter ===\n");

        Path rep = Paths.get(".");

        out.println("liste de tous les elements.......................................................");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(rep)) {
            for (Path element : stream) {
                printPath(element);
            }
        }

        out.println("\nliste des elements commencant par la lettre b (via DirectoryStream.Filter)................");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(rep, new FiltrePath('b'))) {
            for (Path element : stream) {
                printPath(element);
            }
        }
    }

    private static void printPath(Path element) throws IOException {
        String name = element.getFileName().toString();
        out.print(name + "\t");
        if (name.length() < 8) out.print("\t");
        if (Files.isDirectory(element)) out.print("<REP>\t");
        out.printf("%tc", new Date(Files.getLastModifiedTime(element).toMillis()));
        out.printf("\t%5d octets\n", Files.size(element));
    }
}

class FiltrePath implements DirectoryStream.Filter<Path> {
    private final String prefix;

    public FiltrePath(char lettreDébut) {
        this.prefix = String.valueOf(lettreDébut);
    }

    @Override
    public boolean accept(Path path) {
        return path.getFileName().toString().startsWith(prefix);
    }
}
