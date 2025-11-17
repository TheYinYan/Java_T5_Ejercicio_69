public class App {
    public static void main(String[] args) throws Exception {
        int altura = Integer.parseInt(System.console().readLine("Introduzca la altura de la pirámide maya: "));
        for (int i = 1; i <= altura; i++) {
            for (int j = altura; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i + 4); j++) {
                if (i % 2 != 0 || j < (2 * i) / 2 + 1 || j > (2 * i) / 2 + 4) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
