// The standard way of writing a Java File Handling program is to use try-with-resources. 
// It automatically closes the input and output streams, even if an exception occurs.




import java.io.*;

public class FileRWDemo {

    public static void main(String[] args) {

        // Define source and destination file paths
        String path1 = "C:\\JuneJava\\input.txt";
        String path2 = "C:\\JuneJava\\output.txt";

        // Declare file handling resources
        FileReader fr = null;
        FileWriter fw = null;

        try {

            // Initialize file reading and writing streams
            fr = new FileReader(path1);
            fw = new FileWriter(path2);

            int data;

            // Read data from source file and write into destination file
            while ((data = fr.read()) != -1) {
                fw.write(data);
            }

            System.out.println("File copied successfully!");

        } catch (IOException e) {

            // Handle input/output exceptions
            System.out.println("Error: " + e.getMessage());

        } finally {

            // Close resources after file operations
            try {
                if (fr != null) fr.close();
                if (fw != null) fw.close();

            } catch (IOException e) {
                System.out.println("Error while closing files: " + e.getMessage());
            }
        }
    }
}
