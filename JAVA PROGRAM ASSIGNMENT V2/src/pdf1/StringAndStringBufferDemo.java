package pdf1;

public class StringAndStringBufferDemo {
    public static void main(String[] args) {
        String str = "Hello World";

        System.out.println("1. Original: " + str);
        System.out.println("2. Length: " + str.length()); // 11
        System.out.println("3. Char at 1: " + str.charAt(1)); // e
        System.out.println("4. Substring: " + str.substring(0, 5)); // Hello
        System.out.println("5. Uppercase: " + str.toUpperCase()); // HELLO WORLD
        System.out.println("6. Equals: " + str.equals("Hello World")); // true
        System.out.println("7. Index of W: " + str.indexOf('W')); // 5
        System.out.println("8. Replace l->*: " + str.replace('l', '*')); // He**o Wor*d

        String s2 = "  Hi  ";
        System.out.println("9. Trim: '" + s2.trim() + "'"); // Hi
        System.out.println();

        StringBuffer sb = new StringBuffer("Hello");

        System.out.println("1. Original: " + sb);
        sb.append(" World");
        System.out.println("2. Append: " + sb); // Hello World

        sb.insert(5, "Java ");
        System.out.println("3. Insert: " + sb); // HelloJava World

        sb.delete(5, 9);
        System.out.println("4. Delete: " + sb); // Hello World

        sb.reverse();
        System.out.println("5. Reverse: " + sb); // dlroW olleH

        System.out.println("6. Capacity: " + sb.capacity()); // 23
        sb.setCharAt(0, 'J');
        System.out.println("7. SetCharAt: " + sb); // JlroW olleH
    }
}
