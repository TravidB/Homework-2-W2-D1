package com.github.tb25;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int[] arr1 = {84, 3, 7,	1,	9,	6,	2,	5};
        Main m = new Main();
        m.lomutoPartition(arr1);
        m.hoarePartition(arr1);
    }

    public int[] lomutoPartition (int[] arr){

        if(arr == null || arr.length < 2){
            return arr;
        }

        int i = -1;
        int j = 0;
        int pivot = arr.length-1;

        while(j < arr.length-1){
            if(arr[j] < arr[pivot]) {
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
            j++;
        }

        int tempVal = arr[i+1];
        arr[i+1] = arr[pivot];
        arr[pivot] = tempVal;

        for(int e : arr){
            System.out.print(e+" ");
        }

        return arr;
    }

    public int[] hoarePartition (int[] arr){

        if(arr == null || arr.length < 2){
            return arr;
        }


        int low = 0;
        int high = arr.length-2;
        int pivot = arr.length-1;

        while(low < high){
            while(arr[low] < arr[pivot]){
                low++;
            }
            while(arr[high] > arr[pivot]){
                high--;
            }

            if(arr[low] > arr[pivot] && arr[high] < arr[pivot]){
                int temp = arr[low];
                arr[low] = arr[high];
                arr[high] = temp;
                low++;
                high--;
            }

            int temp = arr[low];
            arr[low] = arr[pivot];
            arr[pivot] = temp;
        }

        for(int e : arr){
            System.out.print(e+" ");
        }

        return arr;
    }
}