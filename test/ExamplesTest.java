import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class ExamplesTest {

    @ParameterizedTest
    @ValueSource(strings = {
        "BurgerKraliUygulamasi.Main", "Composition.Main", "Constructor.Main", "Extensibility.Main",
        "Inheritance.Main", "InheritanceExample1.Main", "InheritanceExample2.Main",
        "InheritanceExample3.Main", "MethodlaraNesneYollamak.Main", "Polymorphism.Main",
        "Polymorphism.Main2", "StaticVeFinal.Main"
    })
    void everyExampleRunsAndPrintsSomething(String mainClass) {
        String output = outputOf(() ->
            Class.forName(mainClass).getMethod("main", String[].class).invoke(null, (Object) new String[0]));
        assertTrue(!output.isBlank(), mainClass + " printed nothing");
    }

    @Test
    void burgerTotalIncludesExtras() {
        var burger = new BurgerKraliUygulamasi.SagliklaBurger("Beyaz", 5.50);
        burger.ekleIlaveUrun1("Kola", 3.90);
        burger.ekleSaglikliUrun1("Domates", 3.00);
        assertEquals(12.40, burger.hamburgerBilgileri(), 0.001);
    }

    @Test
    void subclassesArePrintedWithTheirOwnName() {
        String output = outputOf(() -> Polymorphism.Main2.main(new String[0]));
        assertTrue(output.contains("Kare alanı : 25.0"), output);
        assertTrue(output.contains("Dikdörtgen alanı : 88.0"), output);
    }

    @Test
    void squareKeepsBothSidesEqual() {
        var square = new Inheritance.Kare();
        square.setBoy(7);
        assertEquals(7, square.getEn());
    }

    private static String outputOf(Executable action) {
        PrintStream original = System.out;
        var buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
        try {
            assertDoesNotThrow(action);
        } finally {
            System.setOut(original);
        }
        return buffer.toString(StandardCharsets.UTF_8);
    }
}
