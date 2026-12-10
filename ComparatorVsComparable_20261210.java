```java
import java.util.*;

public class ComparatorVsComparable {

    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        // populate list
        sortWithComparable(list);
        sortWithComparator(list);
    }

    public static void sortWithComparable(List<String> list) {
        Collections.sort(list);
    }

    public static void sortWithComparator(List<String> list) {
        Collections.sort(list, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
