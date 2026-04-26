package HW.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Tasks {

//    1
    public static List<Integer> getSquaresOfEvenNumbers(List<Integer> list) {
         return list.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .collect(Collectors.toList());
    }

//    2
    public static Map<String, List<String>> getGroupByTheFirstLetter(List<String> list) {
        return list.stream()
                .collect(Collectors.groupingBy(
                        s -> s.substring(0, 1)
                ));
    }

//    3
    public static double getAverageLengthOfTheRowInTheList(List<String> list) {
        return list.stream()
                .mapToInt(String::length)
                .average()
                .orElse(0.0);
    }

//    4
    public static String getLongestWord(List<String> list) {
        return list.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse(null);

    }

//    5
    public static Map<String, Long> getFrequencyOfWords(List<String> list) {
        return list.stream()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()));
    }

//    6

//    7
    public static List<Integer> getFlatList(List<List<Integer>> listOfList) {
        return listOfList.stream()
                .flatMap(List::stream)
                .distinct()
                .sorted()
                .toList();
    }

//    8
//    min, max, avg, sum, count.
//    public static Map<String, Integer> getCustomCollector(List<Integer> list) {
//        return list.stream()
//                .collect(Collectors.toMap(
//                        min -> min.
//                ))
//    }

//    9
    public static List<HW.StreamAPI.Product> filterProducts(List<HW.StreamAPI.Product> products,
                                                            double minPrice,
                                                            double maxPrice,
                                                            String category) {
        return products.stream()
                .filter(product -> product.getPrice() >= minPrice && product.getPrice() <= maxPrice)
                .filter(product -> product.getCategory() != null && product.getCategory().equals(category))
                .sorted(Comparator.comparing(HW.StreamAPI.Product::getPrice))
                .collect(Collectors.toList());
    }


    public static void main(String[] args) {
//        1
        List<Integer> example1 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println(Tasks.getSquaresOfEvenNumbers(example1));

//        2
        List<String> example2 = List.of("Аня", "Боря", "Алексей", "Борис", "Анна");
        System.out.println(Tasks.getGroupByTheFirstLetter(example2));


//        3
        List<String> example3 = List.of("Hello", "World", "Java", "Stream");
        System.out.println(getAverageLengthOfTheRowInTheList(example3));

//        4
        List<String> example4 = List.of("Hello", "World", "Javaaaaa", "Stream");
        System.out.println(getLongestWord(example4));

//        5
        List<String> example5 = List.of("Hello", "World", "Javaaaaa", "Javaaaaa" , "Stream");
        System.out.println(getFrequencyOfWords(example5));

//       6

//       7
        List<List<Integer>> example6 = List.of(
                List.of(5, 6, 7, 8, 9, 10),
                List.of(1, 2, 3, 8, 9, 10),
                List.of(1, 2, 3, 4, 5, 11 )
        );
        System.out.println(getFlatList(example6));

//        8

//        9
        List<HW.StreamAPI.Product> products = Arrays.asList(
                new HW.StreamAPI.Product("Gaming Laptop", 1499.99, "Electronics"),
                new HW.StreamAPI.Product("Wireless Mouse", 29.99, "Electronics"),
                new HW.StreamAPI.Product("Science Textbook", 45.50, "Education"),
                new HW.StreamAPI.Product("Mechanical Keyboard", 120.00, "Electronics"),
                new HW.StreamAPI.Product("Hiking Backpack", 89.95, "Outdoor"),
                new HW.StreamAPI.Product("Coffee Maker", 69.99, "Home Appliances"),
                new HW.StreamAPI.Product("Novel Book", 19.99, "Education"),
                new HW.StreamAPI.Product("Smartphone", 799.00, "Electronics"),
                new HW.StreamAPI.Product("Yoga Mat", 35.00, "Sports"),
                new HW.StreamAPI.Product("Desk Lamp", 49.99, "Home"),
                new HW.StreamAPI.Product("Tablet", 349.50, "Electronics"),
                new HW.StreamAPI.Product("Water Bottle", 15.99, "Outdoor")
        );
        System.out.println(Tasks.filterProducts(products, 22.0, 1100.0, "Electronics"));
    }


}

