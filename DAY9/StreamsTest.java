package DAY9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsTest {

    public static void main(String[] args) {

        /*
         * 
         * map()
         * Transform each element
         * filter()
         * Select elements by predicate
         * sorted()
         * Sort elements
         * distinct()
         * Remove duplicates
         * limit(n)
         * Take only first n elements
         * skip(n)
         * Skip first n elements
         * peek()
         * For debugging (acts like forEach)
         * flatMap()
         * Flattens nested structure
         * 
         * --------------------------------------------
         * collect()
         * Reduce to a collection or custom result
         * forEach()
         * Perform an action for each element
         * reduce()
         * Reduce to a single value
         * count()
         * Count elements
         * min(), max()
         * Find minimum or maximum
         * anyMatch()
         * Returns true if any match the predicate
         * allMatch()
         * Returns true if all match
         * noneMatch()
         * Returns true if none match
         * findFirst()
         * Returns the first element
         * findAny()
         * Returns any element (useful in parallel)
         * 
         * -----------------------------------------------
         * 
         * Category
         * Method Name
         * Description
         * ✅ To Collection
         * toList()
         * Collects elements into a List
         * toSet()
         * Collects elements into a Set
         * toCollection(Supplier)
         * Collects elements into a custom collection type
         * 🧮 Aggregation
         * counting()
         * Counts the number of input elements
         * summingInt(ToIntFunction)
         * Sums integers
         * summingLong(ToLongFunction)
         * Sums longs
         * summingDouble(ToDoubleFunction)
         * Sums doubles
         * averagingInt(ToIntFunction)
         * Average of integers
         * averagingLong(ToLongFunction)
         * Average of longs
         * averagingDouble(ToDoubleFunction)
         * Average of doubles
         * reducing(...)
         * Reduces elements using an accumulator
         * 🧮 Min/Max
         * minBy(Comparator)
         * Minimum element by comparator
         * maxBy(Comparator)
         * Maximum element by comparator
         * 🔁 Grouping & Partitioning
         * groupingBy(Function)
         * Groups by classifier function
         * groupingBy(Function, Collector)
         * Groups with downstream collector
         * groupingBy(Function, Supplier, Collector)
         * Custom map type
         * partitioningBy(Predicate)
         * Partitioning into 2 groups (true/false)
         * partitioningBy(Predicate, Collector)
         * Partitioning with downstream
         * 🔗 Joining Strings
         * joining()
         * Concatenates elements as string
         * joining(CharSequence delimiter)
         * Concatenates with delimiter
         * joining(delimiter, prefix, suffix)
         * Adds prefix/suffix
         * 🧪 Mapping
         * mapping(Function, Collector)
         * Applies a mapper before collecting
         * 🛠️ Customization
         * collectingAndThen(...)
         * Post-process after collecting
         * 
         */

        List<String> list1 = Arrays.asList("aaaq", "bbbsd", "sdf", "sdfs", "sdf", "jj");

        // final Map<Integer, String> map1 = new HashMap<>();
        // HashMap<Integer, Long> map = list.stream()
        // .collect(Collectors.groupingBy(str -> str.length(), map1,
        // Collectors.counting()));

        // System.out.println(map);

        // String first = Stream.of("apple", "banana")
        // .collect(Collectors.collectingAndThen(Collectors.toList(),
        // list -> list.stream().m));

        Optional<String> name = Optional.ofNullable("abc");

        String nameStr = name.orElse("hh");
        nameStr = name.orElseGet(() -> "ss");
         
        System.out.println(nameStr);

        name.ifPresent((val) -> System.out.println(val));
        name.ifPresentOrElse((val) -> System.out.println(val),()->System.out.println("s"));
     


    }

}
