package ejercicio1;

import java.util.Scanner;

public class principal {
    static void main() {


        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int resultado= num*(num-1);


    factorial(num);

        for (int i =1; i<=num; i++) {
            System.out.println(resultado*i);

        }


    }
    private static void factorial(int num){
    }
}
