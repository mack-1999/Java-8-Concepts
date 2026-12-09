import java.util.Optional;

public class OptionalClassExample {
    public static void main(String[] args) {

        //Todo: Ways to create Optional objects
        Optional<String> name = Optional.of("Mack");
        Optional<String> nullName = Optional.ofNullable(null);
        Optional<String> emptyName = Optional.empty();

        //Todo: Optional Class methods

        if(name.isPresent()){
            String getName = name.get(); //? Might throw "NoSuchElementException" if value is not present, not recommanded to use.
        }
        
        name.ifPresent(n -> System.out.println("Name is: " + n)); // Output: Name is: Mack

        String getName = emptyName.orElse("Unknown");
        System.out.println(getName);
        // orElseGet()
        // orElseThrow()
        // ifPresentOrElse()
    }
}

/* 
    Optional class in Java 8 is a container object which may or may not contain a non-null value. 
    It is designed to help avoid NullPointerExceptions and
    make your code more expressive regarding the presence or absence of values. 
*/