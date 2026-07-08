package src;
import java.io.*;

public class FileMerge {

    public static void main(String[] args) {

        try {

            BufferedWriter bw = new BufferedWriter(new FileWriter("merged.txt"));

            BufferedReader br1 = new BufferedReader(new FileReader("file1.txt"));

            String line;

            while ((line = br1.readLine()) != null) {

                bw.write(line);
                bw.newLine();

            }

            br1.close();

            BufferedReader br2 = new BufferedReader(new FileReader("file2.txt"));

            while ((line = br2.readLine()) != null) {

                bw.write(line);
                bw.newLine();

            }

            br2.close();
            bw.close();

            System.out.println("File berhasil digabung.");

        } catch (IOException e) {

            System.out.println(e.getMessage());

        }

    }

}