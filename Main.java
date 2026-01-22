package org.example;

import java.io.File;
import java.util.Random;
import java.util.Scanner;
import java.io.IOException;
import java.io.FileWriter;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        while (true){
            Scanner sc = new Scanner(System.in);
            System.out.println("Menu: ");
            System.out.println("1 Stworz plik");
            System.out.println("2 Sortuj liczby");
            System.out.println("3 Wyszukaj liczbe");
            System.out.println("4 Zakoncz program");
            int option = sc.nextInt();
            switch (option){
                case 1:
                    createFile();
                    break;
                case 2:
                    sortFile();
                    break;
                case 3:
                    //findNumber();
                    break;
                case 4:
                    System.exit(-1);
                    break;
                default:
                    System.out.println("No such option found");
                    break;
            }
        }
    }
    public static void createFile(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Wpisz ile liczb chcesz wygenerowac (min. 50)");
        int numOfRecords = sc.nextInt();
        if(numOfRecords>= 50){
            try{
                File mainFile = new File("mainfile.txt");
                if(mainFile.createNewFile()){
                    FileWriter mainFileWriter = new FileWriter("mainfile.txt");
                    Random random = new Random();
                    for(int i = 0; i<numOfRecords; i++){
                        int randNum = (int)(Math.random() * 100 + 1);
                        mainFileWriter.write("Record "+i+" "+randNum+"\n");
                    }
                    mainFileWriter.close();
                    System.out.println("File was creted and the data was added");
                }else{
                    System.out.println("File wasnt created");
                }
            }
            catch (IOException e){
                System.out.println("A problem occurred");
                e.printStackTrace();
            }
        }else{
            System.out.println("The number must be min 50");
        }
    }
    public static void sortFile(){

    }
}
