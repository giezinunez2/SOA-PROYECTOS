/**
 * 
 */
package edi.itq.math;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.itq.math.TableGenerator;

/**
 * 
 */
class TableObjectGeneratorTest {

    @Test
    void generarTablaTest() {
        TableGenerator tableGenerator = new TableGenerator();
        String[] tabla = tableGenerator.generarTabla(7);
        String expectedResult = "2 x 7 = 14";
        assertEquals(expectedResult, tabla[1]);
        assertEquals("7 x 7 = 49", tabla[6]);
    }

    @Test
    void generarTablasTest() {
        TableGenerator tableGenerator = new TableGenerator();
        String[][] tablas = tableGenerator.generarTablas(4, 5, 9);
        String expectedResult = "7 x 4 = 28";
        String expectedResult2 = "2 x 9 = 18";
//        System.out.println(tablas[0][0]);
//        for (int i = 0; i < tablas.length; i++) {
//            for (int j = 0; j < tablas[i].length; j++) {
//                System.out.println(tablas[i][j]);
//            }
//        }
        assertEquals(expectedResult, tablas[0][6]);
        assertEquals(expectedResult2, tablas[2][1]);
    }
}