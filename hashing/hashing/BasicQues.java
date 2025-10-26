import java.util.HashMap;
import java.util.Map;

public class BasicQues {

    static int maxFrequency(int[] arr){
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (int i : arr) {
            if (!map.containsKey(i)) {
                map.put(i, 1);
            }
            else{
                map.put(i, map.get(i)+1);
            }
        }
        int maxFreq = 0; int ansKey = -1;
        for (var i : map.entrySet()) {
            if (i.getValue()>maxFreq) {
                maxFreq = i.getValue();
                ansKey = i.getKey();
            }
        }
        return ansKey;
    }

    static HashMap<Character, Integer> makeFreqMap(String str){
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            Character ch = str.charAt(i);
            if (!map.containsKey(ch)) {
                map.put(ch, 1);
            }
            else{
                map.put(ch, map.get(ch)+1);
            }
        }
        return map;
    }

    static boolean isAnagram1(String s, String t){
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> map1 = makeFreqMap(s);
        HashMap<Character, Integer> map2 = makeFreqMap(t);
        return map1.equals(map2);
    }

    static boolean isAnagram(String s, String t){
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> map = makeFreqMap(s);
        for (int i = 0; i < t.length(); i++) {
            Character ch = t.charAt(i);
            if(!map.containsKey(ch)) return false;
            map.put(ch, map.get(ch)-1);
        }
        for (Integer i : map.values()) {
            if (i != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        
    }
}
