import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class CSVReader{
    ArrayList<Student> students = new ArrayList<>();
    public ArrayList<Student> readCSV() throws IOException {


        BufferedReader bufferedReader=new BufferedReader(new FileReader("student_results_subject_names.csv"));//OPEN FILE

        // SKIP LINES
        bufferedReader.readLine();
        String line;

        // READ THE FILE UPTO LAST
        while ((line = bufferedReader.readLine()) != null){
            String[] data = line.split(",");

            Student student= new Student(data[0],
                    data[1],
                    data[2],
                    data[3],
                    data[4],
                    data[5],
                    data[6],
                    data[7],
                    data[8],
                    data[9],
                    data[10],
                    data[11],
                    Float.parseFloat(data[12] ),
                    Float.parseFloat(data[13]));

            students.add(student);
        }


            return students;
    }

}
