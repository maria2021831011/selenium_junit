package org.example.lab2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class FoodItemTest {
    Customer customer;
    FoodItem rice;
    Order order;
    @BeforeEach
    void setup(){
        customer=new Customer("maria");
        rice=new FoodItem("rice",120);
        order=new Order(customer);


    }
    //Test that adding a food item updates the order items correctly
    @Test
    // Add Food Item to Order
    void addOrder() {
        order.addItem(rice, 1);
        Map<FoodItem, Integer> itemList = new HashMap<>();
        itemList.put(rice, 1);
        assertEquals(itemList, order.getItems());
    }

    //Place an Order Successfully

    @Test
        // Place an Order Successfully
    void placeOrder() {
        order.addItem(rice, 1);
        assertFalse(order.isPlaced());
        order.placeOrder();
        assertTrue(order.isPlaced());
    }

    //Place Empty Order

    @Test
        // Place Empty Order
    void placeEmptyOrder() {
        assertEquals(0, order.getItems().size());
        IllegalStateException exception = assertThrows(IllegalStateException.class, order::placeOrder);
        assertEquals("Order must have items", exception.getMessage());
    }


    @Test
        // Cancel a Placed Order
    void cancelOrder() {
        order.addItem(rice, 1);
        assertFalse(order.isPlaced());
        order.placeOrder();
        assertTrue(order.isPlaced());
        order.cancelOrder();
        assertFalse(order.isPlaced());
    }


    @Test
        // Cancel a Non-Placed Order
    void cancelNonPlacedOrder() {
        assertFalse(order.isPlaced());
        IllegalStateException exception = assertThrows(IllegalStateException.class, order::cancelOrder);
        assertEquals("Order not placed", exception.getMessage());
    }

    @Test
        // Calculate Total Order Price
    void calculateTotal() {
        order.addItem(rice, 1);
        assertEquals(rice.getPrice() * 1, OrderUtils.calculateTotal(order));
    }
//Add Same Item Twice
@Test
// Add Same Item Twice
void addItemTwice() {
    order.addItem(rice, 1);
    Map<FoodItem, Integer> itemList = new HashMap<>();
    itemList.put(rice, 1);
    assertEquals(itemList, order.getItems());
    itemList.clear();
    itemList.put(rice, 2);
    order.addItem(rice, 1);
    assertEquals(itemList, order.getItems());
}
}