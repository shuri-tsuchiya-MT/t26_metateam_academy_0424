package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
        int N = 10;
        int A = 30;
        System.out.println(A-N);
        // 問2
        int n = 50;
        int m = 3;
        int p = 10;
        System.out.println(n-m*p);
        // 問3
        String[] message = {"book", "pen", "car", "computer"};
        int maxLength = message[0].length();
        int minLength = message[0].length();
        for (int i = 0; i < message.length; i++ ) {
            int B = message[i].length();
           
            if (B > maxLength) {
                maxLength = B;
            }
            if (B < minLength) {
                minLength = B;
            }
        }
        int baratsuki = maxLength - minLength;
        System.out.println(baratsuki);
    }
}
