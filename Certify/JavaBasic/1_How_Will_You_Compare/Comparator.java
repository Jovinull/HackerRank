import java.util.Arrays;
import java.util.Scanner;

public class Comparator {

    boolean compare(String a, String b) {
        return a.equals(b);
    }

    boolean compare(int a, int b) {
        return a == b;
    }

    boolean compare(int[] a, int[] b) {
        return Arrays.equals(a, b);
    }

    private static int[] readInts(Scanner sc) {
        return Arrays.stream(sc.nextLine().trim().split("\\s+"))
                     .mapToInt(Integer::parseInt)
                     .toArray();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Comparator cmp = new Comparator();
        int t = Integer.parseInt(sc.nextLine().trim());

        while (t-- > 0) {
            boolean same;
            switch (Integer.parseInt(sc.nextLine().trim())) {
                case 1:
                    same = cmp.compare(sc.nextLine(), sc.nextLine());
                    break;
                case 2:
                    same = cmp.compare(
                            Integer.parseInt(sc.nextLine().trim()),
                            Integer.parseInt(sc.nextLine().trim()));
                    break;
                case 3:
                    sc.nextLine();
                    same = cmp.compare(readInts(sc), readInts(sc));
                    break;
                default:
                    continue;
            }
            System.out.println(same ? "Same" : "Different");
        }
        sc.close();
    }
}
