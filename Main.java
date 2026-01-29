import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Wpisz dolną granicę liczb tablicy: ");
        int min = sc.nextInt();
        System.out.println("Wpisz górną granicę liczb tablicy: ");
        int max = sc.nextInt();
        Integer[] tab = new Integer[10];
        Random random = new Random();
        for(int i = 0; i<10; i++){
            int randomNum = random.nextInt((max - min) + 1) + min;
            tab[i] = randomNum;
        }
        for(int i = 0; i< tab.length - 1; i++){
            for(int j = 0; j< tab.length - 1 - i; j++){
                if((tab[j+1]) != null && tab[j] > tab[j+1] && tab[j] != null){
                    Integer previousNum = tab[i];
                    tab[j] = tab[j+1];
                    tab[j+1] = previousNum;
                }
            }
        }
        for(int i = 0; i<10; i++){
            System.out.println(tab[i]);
        }
    }
}
