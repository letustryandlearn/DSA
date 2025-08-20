package DAY9;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;



public class Java8 {

    /*
     * 
     * 1.Functional Interfaces
     * 
     * 
     * 2.Stream APIS
     * 
     * 3.Optional
     * 
     * 
     */


     static class User {
        private String name;

        public User(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }
    }
    public static void main(String[] args) {

        Function<String, Integer> lengthFunction = (str) -> str.length();
        System.out.println(lengthFunction.apply("Hello"));

        Predicate<String> pre = (str) -> str.length() == 5;
        System.out.println(pre.negate().test("hello"));


        Supplier<Integer> supplier = () -> 2;
        System.out.println(supplier.get());

        Consumer<String> consumer = (str) -> System.out.println(str);
        consumer.accept("hello");



        Function<String, User> userCreator = User::new;
        User user = userCreator.apply("Namish");

        System.out.println(user.getName()); // Namish




        // Stream.iterate(0, n -> n <= 10, n -> n + 1)
        //         .forEach(System.out::println);
        
        // List<String> copy = List.copyOf(List.of("x", "y"));
        // copy.add("ee");

        var stats = Stream.of(1, 2, 3, 4, 5)
    .collect(Collectors.teeing(
        Collectors.summingInt(i -> i),
        Collectors.counting(),
        (sum, count) -> sum / count
                ));
    
                System.out.println(stats);

        










    }

}
