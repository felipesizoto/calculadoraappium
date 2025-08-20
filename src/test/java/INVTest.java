import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumBy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.io.File;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class INVTest extends BaseTest {

    static class InvData {
        public String numero;
        public String resultadoEsperado;
    }

    @Test
    @DisplayName("Testes de potência ao quadrado via botão INV - Data Driven")
    public void testInv() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        List<InvData> testData = mapper.readValue(
                new File("src/test/resources/inv.json"),
                mapper.getTypeFactory().constructCollectionType(List.class, InvData.class)
        );

        boolean primeiraExecucao = true;

        for (InvData data : testData) {
            // Limpar visor
            driver.findElement(AppiumBy.accessibilityId("clear")).click();

            if (primeiraExecucao) {
                driver.findElement(AppiumBy.accessibilityId(data.numero)).click();
                driver.findElement(AppiumBy.accessibilityId("Expand")).click();
                driver.findElement(AppiumBy.accessibilityId("show inverse functions")).click();
                primeiraExecucao = false;
            } else {
                driver.findElement(AppiumBy.accessibilityId(data.numero)).click();
            }

            // Botão ao quadrado
            driver.findElement(AppiumBy.accessibilityId("squared")).click();
            // Igual
            driver.findElement(AppiumBy.accessibilityId("equals")).click();

            // Validar resultado
            String result = driver.findElement(AppiumBy.id("com.google.android.calculator:id/result_final")).getText();
            assertEquals(data.resultadoEsperado, result);
        }
    }
}
