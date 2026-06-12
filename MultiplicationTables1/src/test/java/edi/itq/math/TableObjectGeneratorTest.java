/**
 * 
 */
package edi.itq.math;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import edu.itq.dto.Request;
import edu.itq.dto.Response;
import edu.itq.math.TableObjectGenerator;

/**
 * 
 */
class TableObjectGeneratorTest {

    @Test
    void generarTablaTest() {
        TableObjectGenerator tableObjectGenerator = new TableObjectGenerator();
        Request request = new Request();
        request.setNumero(7.0);
        Response response = tableObjectGenerator.generarTabla(request);
        assertEquals(7.0, response.getTabla().get(0).getResultado(), 0);
        assertEquals(56.0, response.getTabla().get(7).getResultado(), 0);
        System.out.println(response.getTabla());
    }
}
        