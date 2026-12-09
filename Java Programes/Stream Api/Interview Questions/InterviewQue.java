import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class InterviewQue {
    public static void main(String[] args) {
        
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> intNumbers = List.of(17,17,1,2,3,4,5,6,7,8,9,10,1,2,3,4);

        //todo: Q1. How to find even numbers in a list?
        List<Integer> evenNumbers = numbers.stream().filter(num -> num % 2 == 0).toList();
        //System.out.println("Even Numbers: "+evenNumbers);

        //todo: Q2. Find duplicate elements in list
        List<Integer> numlist = Arrays.asList(1,2,3,2,4,5,1);
        
        List<Integer> duplicate = numlist.stream()
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .entrySet().stream()
            .filter(e -> e.getValue() > 1)
            .map(Map.Entry::getKey)
            .toList();

        //System.out.println("Duplicates: "+duplicate);

        //todo: Q3. How to find the second highest number in a list?
        Integer secondHighest = intNumbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(null);
        //System.out.println("Second Highest: "+secondHighest);

        Integer highest = intNumbers.stream().sorted(Comparator.reverseOrder()).findFirst().orElse(null);
        System.out.println("Highest Number: "+highest);

        //todo: Q4. Square of all numbers in a list?
        List<Integer> intSquare = numbers.stream().map(num -> num * num).toList();
        //System.out.println("Square of all numbers: "+intSquare);

        //todo: Q5. Merge two arrays, sort them, print only unique numbers
        int[] arr1 = {5, 3, 9, 1, 3};
        int[] arr2 = {8, 3, 5, 2, 9, 7};

        int[] mergedUniqueSorted = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2))
                                            .distinct()   // remove duplicates
                                            .sorted()     // sort the elements
                                            .toArray();   // convert back to array

        //System.out.println("Unique sorted elements: " + Arrays.toString(mergedUniqueSorted));

        //todo: Q6. Print all numbers greater than 5
        //numbers.stream().filter(x -> x > 5).peek(x -> System.out.println("Greater than 5: "+x)).toList();

        double avg = numbers.stream().mapToDouble(Integer::doubleValue).average().orElse(0.0);
        //System.out.println("Average of all numbers in list: "+avg);
        
        //todo: Find all palindromes from a list of strings.
        String[] listOfStrings = {"mack", "mom", "madam", "jack"};

        List<String> palindromes = Arrays.stream(listOfStrings)
            .filter(word -> new StringBuilder(word).reverse().toString().equals(word))
            .collect(Collectors.toList());
        
        //System.out.println("Palindromes: "+palindromes);

        //todo: Convert all strings to uppercase.
        List<String> upperCaseStrings = Arrays.stream(listOfStrings).map(word -> word.toUpperCase()).toList();
        //System.out.println("Uppercase: "+upperCaseStrings);

        //todo: Find the count of elemenet
        List<String> names = Arrays.asList("A","B","C","B","C","A","C");

        long count = names.stream().count();
        //System.out.println("Count of elements: "+count);

        //todo: Find the count of each element
        Map<String, Long> eachCount = names.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        // for(Map.Entry<String, Long> entry : eachCount.entrySet()){
        //     System.out.println(entry.getKey() + " : " + entry.getValue());
        // }

        //todo: Find unique elements.
        List<Integer> duplicatelist = Arrays.asList(1,2,2,3,3,4);
        List<Integer> uniqueElements = duplicatelist.stream().distinct().toList();
        //System.out.println("Unique Elements: "+uniqueElements);
    }
}