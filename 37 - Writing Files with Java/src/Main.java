import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public  static void main(String[] args) throws IOException {
        // FileWriter - Good for small or medium text files
        // Buffered Writer - Better performance for large amounts of text
        // PrintWriter - Best for structured data, like reports and logs
        // FileOutputStream = Best for binary files (img, audio)

        String filePath = "C:\\Users\\rogal\\Desktop\\test.txt";
        String fileContent = "Olá";

        try(FileWriter writer = new FileWriter(filePath)){
            writer.write(fileContent);
            System.out.println("File has been written");
        }
        catch (FileNotFoundException e){
            System.out.println("Could not locate file location");
        }
        catch (IOException e){
            System.out.println("Could not write file");
        }
    }

}
