
public class Pattern {
    public static void main(String[] args) {
        int size = 5;
        int mid = size / 2;
        char[] letters = {'a', 'b', 'c', 'd', 'e'};

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (i == mid) {
                    // Middle row: print entire letters[]
                    System.out.print(letters[j]+" ");
                } else if (j == mid) {
                    // Middle column: print vertical letters
                    System.out.print(letters[i]+" ");
                } else {
                    // Other positions: print space
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}