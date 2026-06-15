package cyclechronicles;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

class ShopTest {

  @Test
  void shouldRejectGravelBikeOrders() {
    Shop shop = new Shop();
    Order order = createOrder(Type.GRAVEL, "Alice");

    boolean accepted = shop.accept(order);

    assertFalse(accepted);
  }

  @Test
  void shouldRejectEBikeOrders() {
    Shop shop = new Shop();
    Order order = createOrder(Type.EBIKE, "Bob");

    boolean accepted = shop.accept(order);

    assertFalse(accepted);
  }

  @Test
  void shouldAcceptAllowedBikeTypeForNewCustomer() {
    Shop shop = new Shop();
    Order order = createOrder(Type.RACE, "Carla");

    boolean accepted = shop.accept(order);

    assertTrue(accepted);
  }

  @Test
  void shouldRejectCustomerWithAlreadyPendingOrder() {
    Shop shop = new Shop();
    // Erst wird ein gültiger Auftrag angenommen, damit der Kunde schon in der Warteschlange ist.
    shop.accept(createOrder(Type.RACE, "Daria"));
    Order secondOrder = createOrder(Type.FIXIE, "Daria");

    boolean accepted = shop.accept(secondOrder);

    assertFalse(accepted);
  }

  @Test
  void shouldAcceptFifthPendingOrderWhenOnlyFourAreOpen() {
    Shop shop = new Shop();
    // Diese vier Aufträge füllen die Warteschlange bis genau unter den Grenzwert.
    addAcceptedOrder(shop, Type.RACE, "Eva");
    addAcceptedOrder(shop, Type.RACE, "Finn");
    addAcceptedOrder(shop, Type.RACE, "Gina");
    addAcceptedOrder(shop, Type.RACE, "Hugo");
    Order fifthOrder = createOrder(Type.SINGLE_SPEED, "Ida");

    boolean accepted = shop.accept(fifthOrder);

    assertTrue(accepted);
  }

  @Test
  void shouldRejectSixthPendingOrderWhenFiveAreAlreadyOpen() {
    Shop shop = new Shop();
    // Diese fünf Aufträge erreichen genau die Grenze, ab der kein weiterer Auftrag mehr geht.
    addAcceptedOrder(shop, Type.RACE, "Jana");
    addAcceptedOrder(shop, Type.RACE, "Kai");
    addAcceptedOrder(shop, Type.RACE, "Lea");
    addAcceptedOrder(shop, Type.RACE, "Mika");
    addAcceptedOrder(shop, Type.RACE, "Nora");
    Order sixthOrder = createOrder(Type.FIXIE, "Omar");

    boolean accepted = shop.accept(sixthOrder);

    assertFalse(accepted);
  }

  private static void addAcceptedOrder(Shop shop, Type type, String customer) {
    // Hilfsmethode: baut einen gültigen Auftrag und legt ihn in die Warteschlange des Shops.
    boolean accepted = shop.accept(createOrder(type, customer));
    assertTrue(accepted);
  }

  private static Order createOrder(Type type, String customer) {
    // Mockito ersetzt hier die noch nicht implementierte Order-Klasse durch ein Test-Dummy.
    Order order = mock(Order.class);
    when(order.getBicycleType()).thenReturn(type);
    when(order.getCustomer()).thenReturn(customer);
    return order;
  }
}
