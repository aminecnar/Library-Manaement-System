
import java.io.*;
import java.util.*;
public class InputReader {
    public static List<String[]> readText(String input) {
            /*Separates lines from files with commas and adds them to the itemList, userList and commandList lists, each line forming a list*/
        List<String[]> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(input))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                data.add(parts);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return data;
    }
}

