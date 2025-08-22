import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FatorialTest extends BaseTest {

    static class FatorialData {
        public String numero;
        public String resultadoEsperado;
    }

    @Test
    @DisplayName("Testes de Fatorial - Data Driven")
    public void testFatorial() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        List<FatorialData> testData = mapper.readValue(
                new File("src/test/resources/fatorial.json"),
                mapper.getTypeFactory().constructCollectionType(List.class, FatorialData.class)
        );

        for (FatorialData data : testData) {
            // Limpar visor
            driver.findElement(AppiumBy.accessibilityId("clear")).click();

            // Digitar número
            for (char c : data.numero.toCharArray()) {
                driver.findElement(AppiumBy.accessibilityId(String.valueOf(c))).click();
            }

            // Botão fatorial
            driver.findElement(AppiumBy.accessibilityId("factorial")).click();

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
