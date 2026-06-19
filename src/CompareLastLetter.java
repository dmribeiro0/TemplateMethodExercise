import java.util.Comparator;

public class CompareLastLetter implements Comparator {
    public int compare(Object o1, Object o2)  {
        String s1 = (String) o1;
        String s2 = (String) o2;
        
        char c1 = s1.charAt(s1.length() - 1);
        char c2 = s2.charAt(s2.length() - 1);

        if (c1 < c2) {
            return -1;
        } else if (c1 > c2) {
            return 1;
        } else {
            return 0;
        }
    }
}
