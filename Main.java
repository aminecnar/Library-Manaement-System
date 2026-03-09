import java.util.List;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please specify the path to the file to read.");
            return;
        }
        List<String[]> itemList= InputReader.readText(args[0]);
        List<String[]> userList= InputReader.readText(args[1]);
        List<String[]>commandList= InputReader.readText(args[2]);
        LibraryManagementSystem library=new LibraryManagementSystem();
        library.commandParser(itemList,userList,commandList,args[3]);

    }
}