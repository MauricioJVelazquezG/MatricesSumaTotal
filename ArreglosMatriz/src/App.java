public class App {
    public static void main(String[] args) throws Exception {
        int[][] arrExample={
            {2,5,0,1},
            {5,1,9,5},
            {9,5,2,8},
            {4,0,0,4},
            {7,5,1,2}
        };
        int suma = 0;
        for (int[] js : arrExample) {
            for (int is : js) {
                suma += is;
            }
        }
        System.out.println(suma);
    }
}
