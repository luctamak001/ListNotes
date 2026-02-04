import static java.lang.IO.println;

void main() {
    String[] arr = new String[5];

    List<String> list = new ArrayList<>();

    List<Integer> nums = List.of(1, 2, 3, 4, 5);

    println(nums);
    println(Arrays.toString(arr));

    // Recommended: Declare as interface type
    List<String> names = new ArrayList<>();

// Also valid: Declare as concrete type
    ArrayList<String> names2 = new ArrayList<>();

// Create with initial values (immutable!)
    List<String> colors = List.of("red", "green", "blue");
    println(colors.size());

    List<String> fruits = new ArrayList<>();

// Adding
    fruits.add("Apple");           // [Apple]
    fruits.add("Banana");          // [Apple, Banana]
    fruits.add(1, "Orange");       // [Apple, Orange, Banana]

// Accessing
    String first = fruits.get(0);  // "Apple"
    int count = fruits.size();     // 3

// Modifying
    fruits.set(0, "Mango");        // [Mango, Orange, Banana]
    fruits.remove("Orange");       // [Mango, Banana]

// Searching
    boolean hasMango = fruits.contains("Mango");  // true
    int index = fruits.indexOf("Banana");         // 1

    List<String> names3 = List.of("Alice", "Bob", "Carol");

    for (int i = 0; i < names3.size(); i++) {
        System.out.println(i + ": " + names3.get(i));
    }
    // Output: 0: Alice, 1: Bob, 2: Carol

    for (String name : names3) {
        System.out.println(name);
    }
    // Output: Alice, Bob, Carol

    List<String> mutableList = new ArrayList<>(List.of("A", "", "B", ""));

    Iterator<String> iter = mutableList.iterator();
    while (iter.hasNext()) {
        String item = iter.next();
        if (item.isEmpty()) {
            iter.remove();  // Safe to remove!
        }
    }
    // mutableList is now [A, B]

    // Both implement List - same interface!
    List<String> arrayList = new ArrayList<>();
    List<String> linkedList = new LinkedList<>();

    // Same methods work on both!
    arrayList.add("Hello");
    linkedList.add("Hello");

}
