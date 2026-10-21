package vn.edu.softwaretesting.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import vn.edu.softwaretesting.core.WebTestBase;
import vn.edu.softwaretesting.pages.CartPage;
import vn.edu.softwaretesting.pages.InventoryPage;
import vn.edu.softwaretesting.pages.LoginPage;
import vn.edu.softwaretesting.pages.LoginPage.LoginResult;

@Tag("web")
@DisplayName("FR-02: Cart")
class CartTest extends WebTestBase {

    private static final String PASSWORD = "secret_sauce";
    private static final String BACKPACK = "Sauce Labs Backpack";
    private static final String BIKE_LIGHT = "Sauce Labs Bike Light";
    private static final String ONESIE = "Sauce Labs Onesie";

    private InventoryPage inventory;
    private CartPage cart;

    private void loginAs(String username) {
        LoginResult result = new LoginPage(driver, baseUrl).open()
                .login(username, PASSWORD);
        assertTrue(result.accepted(), () -> "Login failed for " + username);
        inventory = new InventoryPage(driver);
        cart = new CartPage(driver);
    }

    private void addFirst(int count) {
        for (int i = 0; i < count; i++) {
            inventory.addToCart(InventoryPage.PRODUCTS.get(i));
        }
    }

    @ParameterizedTest(name = "{0}: add {1} product(s), remove [{2}] -> badge {3}")
    @CsvSource({
            "TC-CART-B1, 0, '', 0",
            "TC-CART-B2, 1, '', 1",
            "TC-CART-B3, 6, Sauce Labs Onesie, 5",
            "TC-CART-B4, 6, '', 6",
            "TC-CART-B5, 1, Sauce Labs Backpack, 0"
    })
    void cartSizeBoundaries(String id, int toAdd, String toRemove, int expectedBadge) {
        loginAs("standard_user");

        addFirst(toAdd);
        if (!toRemove.isEmpty()) {
            inventory.removeProduct(toRemove);
        }

        assertEquals(expectedBadge, inventory.badgeCount(), () -> id + ": badge");
        assertEquals(expectedBadge > 0, inventory.isBadgeVisible(), () -> id + ": badge visibility");
        cart.openCart();
        List<String> names = cart.cartProductNames();
        assertEquals(expectedBadge, names.size(), () -> id + ": products in cart " + names);
        if (!toRemove.isEmpty()) {
            assertFalse(names.contains(toRemove), () -> id + ": removed product still in cart");
        }
    }

    @Test
    @Tag("known-bug")
    @DisplayName("TC-CART-B3 [BUG-FR02-1]: problem_user can add 6 products then remove one")
    void problemUserBoundaryFiveProducts() {
        loginAs("problem_user");

        addFirst(6);
        inventory.removeProduct(ONESIE);

        assertEquals(5, inventory.badgeCount());
    }

    @Test
    @Tag("known-bug")
    @DisplayName("TC-CART-B4 [BUG-FR02-1]: problem_user can add all 6 products")
    void problemUserBoundarySixProducts() {
        loginAs("problem_user");

        addFirst(6);

        assertEquals(6, inventory.badgeCount());
    }

    @Test
    @Tag("known-bug")
    @DisplayName("TC-CART-UC02 [BUG-FR02-2]: problem_user can remove on the products page")
    void problemUserRemoveOnProductsPage() {
        loginAs("problem_user");

        inventory.addToCart(BACKPACK);
        inventory.addToCart(BIKE_LIGHT);
        inventory.removeProduct(BACKPACK);

        assertEquals(InventoryPage.ADD, inventory.buttonLabel(BACKPACK));
        assertEquals(1, inventory.badgeCount());
    }
}
