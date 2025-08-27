
public class Practice {

    public static void main(String[] args) {
        int expected = 12;
        int actualResult = 11; // giá trị lấy được từ browser



        if (expected == actualResult || (expected > actualResult && actualResult < 0)) {
            System.out.println("1");
            if (expected > actualResult) {
                System.out.println("2");
            } else {
                System.out.println("3");
            }

        }

    }
}
