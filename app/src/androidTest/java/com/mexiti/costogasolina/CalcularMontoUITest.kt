package com.mexiti.costogasolina

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTextInput
import com.mexiti.costogasolina.ui.theme.CostoGasolinaTheme
import org.junit.Rule
import org.junit.Test
import java.text.NumberFormat

class CalcularMontoUITest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calcularMontoTest_20l_24_95() {
        composeTestRule.setContent {
            CostoGasolinaTheme {
                CostGasLayout()
            }
        }
        composeTestRule.onNodeWithText("Ingresa precio por litro de Gasolina")
            .performTextInput("24.95")
        composeTestRule.onNodeWithText("Litros")
            .performTextInput("20.0")

        val montoEsperado = NumberFormat.getCurrencyInstance().format(499.0)

        composeTestRule.onNodeWithText("Monto Total: $montoEsperado")
            .assertExists()
    }

    @Test
    fun calcularMontoTest_40l_22_35_UI() {
        composeTestRule.setContent {
            CostoGasolinaTheme {
                CostGasLayout()
            }
        }
        
        composeTestRule.onNodeWithText("Ingresa precio por litro de Gasolina")
            .performTextInput("22.35")
            
        composeTestRule.onNodeWithText("Litros")
            .performTextInput("40.0")

        val montoEsperado = NumberFormat.getCurrencyInstance().format(894.0)

        composeTestRule.onNodeWithText("Monto Total: $montoEsperado")
            .assertExists()
    }
}
