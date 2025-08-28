/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec6;
import java.util.Arrays;

public class Exercise13_MergeSortedArrays {
    public static int[] merge(int[] a, int[] b){
        int i=0,j=0,k=0;
        int[] res=new int[a.length+b.length];
        while(i<a.length && j<b.length){
            if(a[i]<=b[j]) res[k++]=a[i++]; else res[k++]=b[j++];
        }
        while(i<a.length) res[k++]=a[i++];
        while(j<b.length) res[k++]=b[j++];
        return res;
    }
    public static void main(String[] args){
        int[] a={1,4,6}, b={2,3,5};
        System.out.println(Arrays.toString(merge(a,b)));
    }
}