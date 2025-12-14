package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        List<CiagZnakow> lista = new ArrayList<>();
        try{
            File file = new File("src/main/resources/2023_1_input.txt");
            Scanner scanner = new Scanner(file);
            while(scanner.hasNextLine()){
                lista.add(new CiagZnakow(scanner.next()));
            }
        }catch (Exception e){
            throw new Exception(e);
        }
        System.out.println(zwrocSume(lista));
    }
    public static int zwrocSume(List<CiagZnakow> lista){
        int sum = 0;
        for (CiagZnakow ciagZnakow :
                lista) {
            sum+= ciagZnakow.zwrocLiczbeDwucyfrowa();
        }
        return sum;
    }
}