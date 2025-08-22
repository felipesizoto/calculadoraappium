import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PercentualTest extends BaseTest {

    static class PercentualData {
        public String valor;
        public String resultadoEsperado;
    }

    @Test
    @DisplayName("Testes de Percentual - Data Driven")
    public void testPercentual() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        List<PercentualData> testData = mapper.readValue(
                new File("src/test/resources/percentual.json"),
                mapper.getTypeFactory().constructCollectionType(List.class, PercentualData.class)
        );

        for (PercentualData data : testData) {
            // Limpar visor
            driver.findElement(AppiumBy.id("com.google.android.calculator:id/clr")).click();

            // Digitar valor
            for (char c : data.valor.toCharArray()) {
                driver.findElement(AppiumBy.id("com.google.android.calculator:id/digit_" + c)).click();
            }

            // Botão %
            driver.findElement(AppiumBy.accessibilityId("percent")).click();

            // Igual
            driver.findElement(AppiumBy.accessibilityId("equals")).click();

            // Validar resultado
            String result = driver.findElement(AppiumBy.id("com.google.android.calculator:id/result_final")).getText();
            assertEquals(data.resultadoEsperado, result);

            // Limpar visor novamente
            driver.findElement(AppiumBy.accessibilityId("clear")).click();
        }
    }
}
