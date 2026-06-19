import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] names = new String[]{"Bob", "Eve", "Alice", "David", "Ivan", "Frank", "Grace", "Charlie", "Heidi", "Judy"};
        
        System.out.println(Arrays.toString(names));
        Arrays.sort(names);
        System.out.println(Arrays.toString(names));
    }
}
