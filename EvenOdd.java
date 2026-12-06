public class EvenOdd {
    public static void main(String[] args) {
        int[] arr = {2, 5, 8, 11, 14};
      for (int num : arr) {
            if (num % 2 == 0)
          System.out.println(num + " Even");
            else
          System.out.println(num + " Odd");
        }
    }
}
