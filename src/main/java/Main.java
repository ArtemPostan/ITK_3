public class Main {
    public static void main(String[] args) {
        // Числа
        Integer[] numbers = {1, 2, 3, 4, 5};

        Integer[] doubled = ArrayUtils.arrayMapping(numbers, (x) -> x * 2);

        for (Integer n : doubled) {
            System.out.print(n + " ");
        }

        System.out.println();

        // Строки
        String[] words = {"java", "code", "array"};

        String[] upperCase = ArrayUtils.arrayMapping(words, (s) -> s.toUpperCase());

        for (String s : upperCase) {
            System.out.print(s + " ");
        }
    }
}