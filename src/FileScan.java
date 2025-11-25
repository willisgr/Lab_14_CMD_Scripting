import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.nio.file.StandardOpenOption.CREATE;
public class FileScan {
    public static void main(String[] args) {
        File selectedFile = null;
        String currLine = "";
        Path filePath = null;
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;
        File workingDir = new File(System.getProperty("user.dir"));

        if (args.length > 0) {
            String fileString = workingDir.toString() + "\\" + args[0];
            selectedFile = new File(fileString);
            filePath = selectedFile.toPath();

        } else {
            JFileChooser chooser = new JFileChooser();
            chooser.setCurrentDirectory(workingDir);
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                filePath = selectedFile.toPath();
            }
        }
        try {
            assert filePath != null;
            InputStream in =
                    new BufferedInputStream(Files.newInputStream(filePath, CREATE));
            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(in));

            while (reader.ready()) {
                currLine = reader.readLine();
                lineCount++;
                String[] wordList = currLine.split("\\s");
                wordCount += wordList.length;
                charCount += currLine.length();
            }
            reader.close();
            System.out.println("File name: " + selectedFile.getName());
            System.out.println("Number of lines in file: " + lineCount);
            System.out.println("Number of words in file: " + wordCount);
            System.out.println("Number of characters in file: " + charCount);
        } catch (FileNotFoundException e) {
            System.out.println("File not found!!!");
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
