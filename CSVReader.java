package src;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {

    public static void main(String[] args) {

        String file = "students.csv";
        String line;
        String pemisah = ",";

        int jumlahBaris = 0;

        try {

            BufferedReader br = new BufferedReader(new FileReader(file));

            while ((line = br.readLine()) != null) {

                String[] data = line.split(pemisah);

                System.out.println("----------------------------");

                for (String isi : data) {
                    System.out.println(isi);
                }

                jumlahBaris++;

            }

            br.close();

            System.out.println("----------------------------");
            System.out.println("Jumlah baris : " + jumlahBaris);

        } catch (IOException e) {

            System.out.println("Terjadi kesalahan : " + e.getMessage());

        }

    }

}