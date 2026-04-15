package org.example;
import java.util.Arrays;
public class mergesort {
    public static int[] sort(int[] a) {
        if (a.length <= 1) return a;
        int mid = a.length / 2;
        int[] left = sort(Arrays.copyOfRange(a, 0, mid));
        int[] right = sort(Arrays.copyOfRange(a, mid, a.length));
        return merge(left, right);
    }
    private static int[] merge(int[] left, int[] right) {
        int[] res = new int[left.length + right.length];
        int i=0, j=0, k=0;
        while (i < left.length && j < right.length) res[k++] = left[i] < right[j] ? left[i++] : right[j++];
        while (i < left.length) res[k++] = left[i++];
        while (j < right.length) res[k++] = right[j++];
        return res;
    }
    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7};
        System.out.println(Arrays.toString(sort(arr)));
    }
}
