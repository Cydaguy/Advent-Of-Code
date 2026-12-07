import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class Day2 {
    public static void main(String[] args) {
        String program;
        var programf = new File("Day2/programDay2.txt");
        try(var sc = new Scanner(programf)) {
            program = sc.nextLine();
            System.out.println(findMaxDistance(program));
        }
        catch(FileNotFoundException f) {
            System.out.println("Nah");
        }
    }

    public static int findDistance(String p) {
        int location = 0;
        int distGone = 0;
        String path = "roygbv";
        while(p.length()>0) {
            String temp = p.substring(0,1);
            for(int i = 1; i < path.length(); i++) {
                if(path.substring(i,i+1).equals(temp)) {
                    distGone += i;
                    location = i;
                    break;
                }
            }
            if(temp.equals(path.substring(0,1))) {
                distGone += 6;
                location = 0;
            }
            String tempPath = path.substring(0,location);
            path = path.substring(location)+tempPath;
            p = p.substring(1);
        }
        return distGone;
    }

    public static int findMaxDistance(String p) {
        int distGone = 0;
        int location = 0;
        HashMap<String, Integer> inventory = new HashMap<>();
        String path = "roygbv";
        for (int i = 0; i < p.length(); i++) {
            String temp = p.substring(i,i+1);
            inventory.put(temp, inventory.getOrDefault(temp, 0)+1);
        }
        while(!inventory.values().stream().allMatch(v -> v == 0)) {
            location = 0;
            String current = path.substring(0,1);
            if(inventory.getOrDefault(current,0)>0) {
                distGone += 6;
                inventory.put(current,inventory.get(current)-1);
            } else {
            for(int i = path.length()-1; i>0; i--) {
                String temp = path.substring(i,i+1);
                if(inventory.getOrDefault(temp,0)>0) {
                    distGone += i;
                    inventory.put(temp,inventory.get(temp)-1);
                    location = i;
                    break;
                }
            }}
            String tempPath = path.substring(0, location);
            path = path.substring(location)+tempPath;
        }
        return distGone;
    }
}
