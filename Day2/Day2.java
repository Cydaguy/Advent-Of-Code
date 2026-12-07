import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Day2 {
    public static void main(String[] args) {
        String program;
        var programf = new File("programDay2.txt");
        try(var sc = new Scanner(programf)) {
            program = sc.nextLine();
            System.out.println(findDistance(program));
        }
        catch(FileNotFoundException f) {
            System.out.println("Nah");
        }
    }

    public static int findDistance(String p) {
        
        return 0;
    }
}
