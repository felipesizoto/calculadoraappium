import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RaizTest extends BaseTest {

    static class RaizData {
        public String valor;
        public String resultadoEsperado;
    }

    @Test
    @DisplayName("Testes de Raiz Quadrada - Data Driven")
    public void testRaiz() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        List<RaizData> testData = mapper.readValue(
                new File("src/test/resources/raiz.json"),
                mapper.getTypeFactory().constructCollectionType(List.class, RaizData.class)
        );

        for (RaizData data : testData) {
            // Limpar visor
            driver.findElement(AppiumBy.accessibilityId("clear")).click();

            // Botão raiz quadrada
            driver.findElement(AppiumBy.accessibilityId("square root")).click();

            // Digitar valor
            for (char c : data.valor.toCharArray()) {
                driver.findElement(AppiumBy.accessibilityId(String.valueOf(c))).click();
            }

            // Igual
            driver.findElement(AppiumBy.accessibilityId("equals")).click();

            // Validar resultado
            String result = driver.findElement(AppiumBy.id("com.google.android.calculator:id/result_final")).getText();
            assertEquals(data.resultadoEsperado, result);

            // Limpar visor
            driver.findElement(AppiumBy.accessibilityId("clear")).click();
        }
    }
}
