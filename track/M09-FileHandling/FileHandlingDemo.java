// File Handling is nothing but the process of reading and writing a file.
// Input.txt ----> data ----> output.txt
// Read ----> FileInputStream ----> Write ----> FileOutputStream

// FileInputStream --> Reads data from a file --> Bytes
// FileOutputStream
// FileReader
// FileWriter
// BufferedReader
// BufferedWriter
// BufferedInputStream
// BufferedOutputStream
// ObjectInputStream
// ObjectOutputStream

import java.io.*;

public class FileHandlingDemo {

    public static void main(String[] args) throws IOException {

        String path1 = "C:\\JuneJava\\input.txt";
        String path2 = "C:\\JuneJava\\output.txt";

        FileInputStream fis = new FileInputStream(path1);
        FileOutputStream fos = new FileOutputStream(path2);

        int data;

        while((data = fis.read())!= -1){
            fos.write(data);
        }

        System.out.println("Sucessfull......");

        fis.close();
        fos.close();

    }
}