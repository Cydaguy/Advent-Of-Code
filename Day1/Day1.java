import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Day1 {

    public static void main(String[] args) {
        int total = 1;
        List<Integer> numList = new ArrayList<>();
        var numFile = new File("Day1/NumbersDay1.txt");
        try (var sc = new Scanner(numFile)){

            while (sc.hasNext()) {
                numList.add(sc.nextInt());
            }
            for(int value: findLeastCommonInts(numList)){
            total *= value;
            }
            }catch(FileNotFoundException f){
                System.out.println("Nah");
            }
            System.out.println(total);
    }

    public static List<Integer> findCommonInts(List<Integer> nums) {
        List<Integer> list = new ArrayList<>();
        Map.Entry<Integer, Integer> common;
        Map.Entry<Integer, Integer> temp;
        HashMap<Integer, Integer> frequencyTable = new HashMap<>();
        for(int num: nums){
            frequencyTable.put(num, frequencyTable.getOrDefault(num, 0)+1);
        }
        do{
            Iterator<Map.Entry<Integer, Integer>> iterator = frequencyTable.entrySet().iterator();
            common = iterator.next();
            for(int i = 1; i < frequencyTable.size(); i++) {
            temp =  iterator.next();
            if(temp.getValue()>common.getValue()){
                common = temp;
            }
            }
            list.add(common.getKey());
            frequencyTable.remove(common.getKey());
        }while(list.size()<3);
        return list;
    }

    public static List<Integer> findLeastCommonInts(List<Integer> nums) {
        List<Integer> list = new ArrayList<>();
        Map.Entry<Integer, Integer> common;
        Map.Entry<Integer, Integer> temp;
        HashMap<Integer, Integer> frequencyTable = new HashMap<>();
        for(int num: nums){
            frequencyTable.put(num, frequencyTable.getOrDefault(num, 0)+1);
        }
        do{
            Iterator<Map.Entry<Integer, Integer>> iterator = frequencyTable.entrySet().iterator();
            common = iterator.next();
            for(int i = 1; i < frequencyTable.size(); i++) {
            temp =  iterator.next();
            if(temp.getValue()<common.getValue()){
                common = temp;
            }
            }
            list.add(common.getKey());
            frequencyTable.remove(common.getKey());
        }while(list.size()<3);
        return list;
    }
}