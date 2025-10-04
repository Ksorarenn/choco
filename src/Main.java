import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int money = in.nextInt();
        int price = in.nextInt();
        int wrap = in.nextInt();
        Solution.chocoCounter(money,price,wrap);
    }
}
class Solution{
    static void chocoCounter(int money,int price, int wrap){
        int result;
        if(money==price){
            System.out.println("Коичество шоколадок: 1");
        }
        int amountOfWraps = money / price;
        result = amountOfWraps + (amountOfWraps / wrap);
        System.out.println("Коичество шоколадок: " + result);
    }
}
