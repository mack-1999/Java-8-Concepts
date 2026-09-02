package String;

class StringExample {

    public static String expand(String input) {
    StringBuilder result = new StringBuilder();

    int i = 0;

    while (i < input.length()) {
        char ch = input.charAt(i++);
        int count = 0;

        while (i < input.length() &&
               Character.isDigit(input.charAt(i))) {
            count = count * 10 + (input.charAt(i) - '0');
            i++;
        }

        for (int j = 0; j < count; j++) {
            result.append(ch);
        }
    }

        return result.toString();
    }

    public static void main(String[] args) {
        String s1 = "Mack"; //! String literals: Gets stored into string pool
        String s2 = new String("Mack"); //! Gets stored into Heap
        String s3 = s1.intern(); //! intern() returns the reference from the String Pool
        String s4 = new String("Mack");
        
        //Checking reference
        System.out.println(s1 == s2); //? False due to memory location is different
        System.out.println(s1 == s3); // True due to reference is same
        System.out.println(s2 == s4); //? False due to stored differently in heap

        //Checking values
        System.out.println(s2.equals(s4)); // True due to it will compare values
        System.out.println(s1.equals(s4)); //? True due to it will compare values
        System.out.println(s2.hashCode() == s4.hashCode()); // True due to same values

        System.out.println(StringExample.expand("a2b4c2")); //? aaabbc
    }
}

//! == Compares reference
//! equals() Compares values