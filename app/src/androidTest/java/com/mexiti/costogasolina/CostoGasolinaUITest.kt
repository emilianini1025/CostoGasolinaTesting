package com.mexiti.costogasolina

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import com.mexiti.costogasolina.ui.theme.CostoGasolinaTheme
import org.junit.Rule
import org.junit.Test
import java.text.NumberFormat

class CostoGasolinaUITest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calcularMonto_22_35_precio_40_litros_sin_propina_UI() {
        composeTestRule.setContent {
            CostoGasolinaTheme {
                CostGasLayout()
            }
        }
        
        // Ingresar precio por litro
        composeTestRule.onNodeWithText("Ingresa precio por litro de Gasolina")
            .performTextInput("22.35")
            
        // Ingresar cantidad de litros
        composeTestRule.onNodeWithText("Litros")
            .performTextInput("40.0")

        // El monto esperado es 22.35 * 40 = 894.0
        val montoEsperado = NumberFormat.getCurrencyInstance().format(894.0)

        // Verificar que el monto total sea el correcto
        composeTestRule.onNodeWithText("Monto Total: $montoEsperado")
            .assertExists("No se encontró el monto total esperado: $montoEsperado")
    }
}
