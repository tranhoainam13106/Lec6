/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6;
import java.util.Arrays;

public class Exercise10_ConcatenateArrays {
    public static int[] concat(int[] a, int[] b){
        int[] res=new int[a.length+b.length];
        System.arraycopy(a, 0, res, 0, a.length);
        System.arraycopy(b, 0, res, a.length, b.length);
        return res;
    }
    public static void main(String[] args){
        int[] a1={1,2,3}, a2={4,5,6};
        System.out.println(Arrays.toString(concat(a1,a2)));
    }
}

