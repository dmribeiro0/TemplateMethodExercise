import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] names = new String[]{"Bob", "Eve", "Alice", "David", "Ivan", "Frank", "Grace", "Charlie", "Heidi", "Judy"};
        Sort sortByLastLetter = new SortByLastLetter();
        Sort sortBySize = new SortBySize();
        
        System.out.println(Arrays.toString(names));

        // Sort using Java's built-in sorting method (alphabetically)
        Arrays.sort(names);
        System.out.println(Arrays.toString(names));

        // Sort by last letter
        sortByLastLetter.sort(names);
        System.out.println(Arrays.toString(names));

        // Sort by size, and if sizes are equal, sort alphabetically
        sortBySize.sort(names);
        System.out.println(Arrays.toString(names));
    }
}
