public class avg_array {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6};
        int sum = 0;

        for (int num : arr) {
            sum += num;
        }

        float average = (float) sum / arr.length;
        System.out.println("Average of array elements: " + average);
    }
}
