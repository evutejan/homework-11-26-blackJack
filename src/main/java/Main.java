public class Main {
    public static int blackJack ( int a, int b){
        if (a > 21) a = 0;
        if (b > 21) b = 0;

        if ( a > b) return a;
        if ( b > a) return b;

    return 0;
    }

    public static void main(String[] args) {
        System.out.println(blackJack(19, 21)); // 21
        System.out.println(blackJack(21, 19)); // 21
        System.out.println(blackJack(19, 22)); // 19

    }
}
