package ru.lab.selenium;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.lab.selenium.pages.DemoblazeCatalogPage;
import ru.lab.selenium.pages.DemoblazeProductPage;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ShoppingCartTest extends BrowserTest {
    @Test
    @DisplayName("7. Добавление MacBook air стоимостью $700 в корзину")
    void addsMacBookToCart() {
        String name = "MacBook air";
        DemoblazeCatalogPage catalog = new DemoblazeCatalogPage(driver, wait).open();
        catalog.selectLaptops();
        catalog.nextPage();
        assertEquals("$700", catalog.productPrice(name));

        DemoblazeProductPage product = catalog.openProduct(name);
        assertEquals(name, product.name());
        assertEquals("$700", product.price());
        assertEquals("Product added", product.addToCart());
    }
}
