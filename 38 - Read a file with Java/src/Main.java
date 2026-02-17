import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args){

        // BufferedReader + FileReader - Best to read files line-by-line
        // FileInputStream - Best for binary files
        // RandomAccessFiles - Best for read/write specific portions of large files


        String filePath = "C:\\Users\\rogal\\Desktop\\test.txt";

        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            String line;
            while ((line = reader.readLine()) != null ){ // if we eun out of lines (null) end while
                System.out.println(line);
            }
        }
        catch (FileNotFoundException e) {
            System.out.println("Could not locate file");
        }
        catch (IOException e){
            System.out.println("Something went wrong");
        }

    }
}
