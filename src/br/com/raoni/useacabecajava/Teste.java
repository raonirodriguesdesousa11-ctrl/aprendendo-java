package br.com.raoni.useacabecajava;

public class Teste {
    public static void main(String[] args) {
        int y = 0;
        int x = 0;

        while (x < 5){
            if (y < 5 ){
                x = x + 1;
                if (y < 3){
                    x = x - 1;
                }
            }
            y= y + 2;
            System.out.print(x+"" + y +" ");
            x++;
        }

    }
}
