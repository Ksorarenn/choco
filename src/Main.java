import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int money = in.nextInt();
        int price = in.nextInt();
        int wrap = in.nextInt();
        System.out.println("Количество шоколадок: " + chocoCounter(money,price,wrap));
    }
    static int chocoCounter(int money,int price,int wrap){
        int result;
        if(money==price){
            return 1;
        }
        int amountOfWraps = money / price;
        result = amountOfWraps + (amountOfWraps / wrap);
        return result;
    }
}
