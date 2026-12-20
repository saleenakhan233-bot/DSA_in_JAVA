public class Main {
    public static void main(String[] args) {

        String str = "hello i am sal";

        char[] arr = str.toCharArray();

        for (int i = 11; i < arr.length; i++) {
            if (arr[i] >= 'a' && arr[i] <= 'z') {
                arr[i] = (char)(arr[i] - 32);
            }
        }

        for (char ch : arr) {
            System.out.print(ch);
        }
    }
}