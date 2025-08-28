/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Clic k nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6;

import java.util.ArrayList;
import java.util.Scanner;
public class Ex6_UnlimitedDataEntry {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        int sum =0;
        int num;
        System.out.println("Nhap cac so nguyen ( nhap -1 de dung): ");
        while (true){
            num = input.nextInt();
            if (num == -1) {
                break ;
            }
            numbers.add(num);
            sum += num;
        }
        System.out.print("Numbers entered:[");
        for (int i=0 ; i<numbers.size() ; i++) {
            System.out.print(numbers.get(i));
        if (i < numbers.size() - 1) {
            System.out.print(", ");
        }
    }
        System.out.print("], the sum is: " +sum);
    }
}
