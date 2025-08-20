import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PercentualTest extends BaseTest {

    static class PercentualData {
        public String valorBase;
        public String percentual;
        public String resultadoEsperado;
    }

    @Test
    @DisplayName("Testes de percentual - Data Driven")
    public void testPercentual() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        List<PercentualData> testData = mapper.readValue(
                new File("src/test/resources/percentual.json"),
                mapper.getTypeFactory().constructCollectionType(List.class, PercentualData.class)
        );

        for (PercentualData data : testData) {
            // Digitar valor base
            for (char c : data.valorBase.toCharArray()) {
                driver.findElement(AppiumBy.accessibilityId(String.valueOf(c))).click();
            }

            // Botão multiplicar
            driver.findElement(AppiumBy.accessibilityId("multiply")).click();

            // Digitar percentual
            for (char c : data.percentual.toCharArray()) {
                driver.findElement(AppiumBy.accessibilityId(String.valueOf(c))).click();
            }

            // Botão percentual e igual
            driver.findElement(AppiumBy.accessibilityId("percent")).click();
            driver.findElement(AppiumBy.accessibilityId("equals")).click();

            // Validar resultado
            String result = driver.findElement(AppiumBy.id("com.google.android.calculator:id/result_final")).getText();
            assertEquals(data.resultadoEsperado, result);

            // Limpar visor
            driver.findElement(AppiumBy.accessibilityId("clear")).click();
        }
    }
}
