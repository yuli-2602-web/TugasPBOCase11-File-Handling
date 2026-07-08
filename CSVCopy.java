package src;
import java.io.*;

public class CSVCopy {

    public static void main(String[] args) {

        try {

            BufferedReader br = new BufferedReader(new FileReader("students.csv"));

            BufferedWriter bw = new BufferedWriter(new FileWriter("students_copy.csv"));

            String line;

            while ((line = br.readLine()) != null) {

                bw.write(line);
                bw.newLine();

            }

            br.close();
            bw.close();

            System.out.println("File berhasil disalin.");

        } catch (IOException e) {

            System.out.println(e.getMessage());

        }

    }

}