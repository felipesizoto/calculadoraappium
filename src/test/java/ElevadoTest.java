import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ElevadoTest extends BaseTest {

    static class ElevadoData {
        public String valorBase;
        public String expoente;
        public String resultadoEsperado;
    }

    @Test
    @DisplayName("Testes de potência - Data Driven")
    public void testElevado() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        List<ElevadoData> testData = mapper.readValue(
                new File("src/test/resources/elevado.json"),
                mapper.getTypeFactory().constructCollectionType(List.class, ElevadoData.class)
        );

        for (ElevadoData data : testData) {
            // Limpar visor
            driver.findElement(AppiumBy.accessibilityId("clear")).click();

            // Digitar valor base
            for (char c : data.valorBase.toCharArray()) {
                driver.findElement(AppiumBy.accessibilityId(String.valueOf(c))).click();
            }

            // Botão potência
            driver.findElement(AppiumBy.accessibilityId("power")).click();

            // Digitar expoente
            for (char c : data.expoente.toCharArray()) {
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
