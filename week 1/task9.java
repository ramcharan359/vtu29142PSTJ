public class task9 {
    public static void main(String[] args) {
        int[] numbers = {12, 5, 18, 7, 24, 3};
        int largest = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > largest) {
                largest = numbers[i];
            }
        }
        System.out.println("Largest number = " + largest);
    }
}
