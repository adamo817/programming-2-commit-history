package part03;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws IOException {
        Path logFile = Path.of("pizza-commits.txt");
        String fileContents = Files.readString(logFile, StandardCharsets.UTF_8);

        Map<String, String> commitsByParent = new HashMap<>();

        String[] commits = fileContents.split("\\R\\s*\\R");

        for (String commit : commits) {
            if (commit.isBlank()) {
                continue;
            }

            String firstLine = commit.split("\\R", 2)[0];

            int parentStart = firstLine.indexOf("(Parent: ");
            if (parentStart == -1) {
                continue;
            }

            String parent = firstLine.substring(
                    parentStart + "(Parent: ".length(),
                    firstLine.lastIndexOf(")"));

            commitsByParent.put(parent, commit);
        }

        String parent = "None";

        while (commitsByParent.containsKey(parent)) {
            String commit = commitsByParent.get(parent);

            System.out.println(commit);
            System.out.println();

            String firstLine = commit.split("\\R", 2)[0];
            String id = firstLine.split(" ")[1];

            parent = id;
        }

        // `fileContents` variable should contain the contents of the pizza log file
        // as in the previous parts. You can check the contents by uncommenting the
        // following line:

        // System.out.println(fileContents);
    }
}
