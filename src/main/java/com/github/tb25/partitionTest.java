package com.github.tb25;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class partitionTest {
    Main m = new Main();

    @Test
    public void partitionLTest1(){
        int[] arr1 = {10,17,19,	21,	44	,55,57	,63,65,	67};
        int[] result = {10, 17, 19, 21, 44, 55, 57, 63, 65, 67};
        assertArrayEquals(m.lomutoPartition(arr1), result);
    }

    @Test
    public void partitionLTest2(){
        int[] arr2 = {};
        int[] result = {};
        assertArrayEquals(m.lomutoPartition(arr2), result);
    }

    @Test
    public void partitionLTest3(){
        int[] arr3 = {84,	3	,7	,1,	9,	6	,2,	5};
        int[] result = {2, 1, 3, 5, 9, 6, 84, 7};
        assertArrayEquals(m.hoarePartition(arr3), result);
    }

    @Test
    public void partitionHTest1(){
        int[] arr1 = {10,17,19,	21,	44	,55,57	,63,65,	67};
        int[] result = {10, 17, 19, 21, 44, 55, 57, 63, 65, 67};
        assertArrayEquals(m.hoarePartition(arr1), result);
    }

    @Test
    public void partitionHTest2(){
        int[] arr2 = {};
        int[] result = {};
        assertArrayEquals(m.lomutoPartition(arr2), result);
    }

    @Test
    public void partitionHTest3(){
        int[] arr3 = {84,	3	,7	,1,	9,	6	,2,	5};
        int[] result = {2, 1, 3, 5, 9, 6, 84, 7};
        assertArrayEquals(m.hoarePartition(arr3), result);
    }
}
