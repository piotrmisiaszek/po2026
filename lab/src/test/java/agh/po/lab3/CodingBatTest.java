package agh.po.lab3;

import org.junit.Test;
import java.util.Map;
import java.util.HashMap;

import static org.junit.Assert.*;
public class CodingBatTest {

    @org.junit.Test
    public void array123() {
        CodingBat cb = new CodingBat();
        assertEquals(true, cb.array123(new int[]{1, 1, 2, 3, 1}));


    }


    @Test
    public void testSum67() {
            CodingBat cb1 = new CodingBat();
            assertEquals(5, cb1.sum67(new int[]{1, 2, 2, 6, 99, 99, 7}));
            assertEquals(4, cb1.sum67(new int[]{1, 1, 6, 7, 2}));
            assertEquals(2, cb1.sum67(new int[]{1, 6, 2, 2, 7, 1, 6, 99, 99, 7}));
            assertEquals(2, cb1.sum67(new int[]{1, 6, 2, 6, 2, 7, 1, 6, 99, 99, 7}));
            assertEquals(18, cb1.sum67(new int[]{2, 7, 6, 2, 6, 7, 2, 7}));

        }



@Test
public void testMapAB4() {
    CodingBat cb = new CodingBat();

    // Przypadek 1: napis a jest dłuższy
    Map<String, String> map1 = new HashMap<>();
    map1.put("a", "aaa");
    map1.put("b", "bb");
    map1.put("c", "cake");

    Map<String, String> expected1 = new HashMap<>();
    expected1.put("a", "aaa");
    expected1.put("b", "bb");
    expected1.put("c", "aaa");

    assertEquals(expected1, cb.mapAB4(map1));


    // Przypadek 2: napis b jest dłuższy
    Map<String, String> map2 = new HashMap<>();
    map2.put("a", "aa");
    map2.put("b", "bbb");
    map2.put("c", "cake");

    Map<String, String> expected2 = new HashMap<>();
    expected2.put("a", "aa");
    expected2.put("b", "bbb");
    expected2.put("c", "bbb");

    assertEquals(expected2, cb.mapAB4(map2));


    // Przypadek 3: napisy mają taką samą długość
    Map<String, String> map3 = new HashMap<>();
    map3.put("a", "aaa");
    map3.put("b", "bbb");
    map3.put("c", "cake");

    Map<String, String> expected3 = new HashMap<>();
    expected3.put("a", "");
    expected3.put("b", "");
    expected3.put("c", "cake");

    assertEquals(expected3, cb.mapAB4(map3));


    // Przypadek 4: brakuje klucza b
    Map<String, String> map4 = new HashMap<>();
    map4.put("a", "aaa");

    Map<String, String> expected4 = new HashMap<>();
    expected4.put("a", "aaa");

    assertEquals(expected4, cb.mapAB4(map4));


    // Przypadek 5: brakuje klucza a
    Map<String, String> map5 = new HashMap<>();
    map5.put("b", "bbb");

    Map<String, String> expected5 = new HashMap<>();
    expected5.put("b", "bbb");

    assertEquals(expected5, cb.mapAB4(map5));


    // Przypadek 6: pusta mapa
    Map<String, String> map6 = new HashMap<>();
    Map<String, String> expected6 = new HashMap<>();

    assertEquals(expected6, cb.mapAB4(map6));
}
}



