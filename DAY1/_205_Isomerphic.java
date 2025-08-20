package DAY1;
import java.util.HashMap;
import java.util.Map;

public class _205_Isomerphic {

    public static void main(String[] args) {

        String s = "eeg";
        String t = "add";

        Map<Character, Character> stMap = new HashMap<>();
        Map<Character, Character> tsMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            Character sCh = s.charAt(i);
            Character tCh = t.charAt(i);
            if (stMap.containsKey(sCh)) {
                if (stMap.get(sCh) != tCh) {
                    System.out.println("not isomorphic");
                    break;
                }
            } else {
                stMap.put(sCh, tCh);
            }
            if (tsMap.containsKey(tCh)) {
                if (tsMap.get(tCh) != sCh) {
                    System.out.println("not isomorphic");
                    break;
                }
            } else {
                tsMap.put(tCh, sCh);
            }
        }

        System.out.println(" isomorphic");

    }

}
