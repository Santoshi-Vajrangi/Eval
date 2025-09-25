package com.example.entity;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        User user = new User(); // No-args constructor
        user.setId(1L);
        user.setName("Santoshi");
        user.setEmail("santoshi@example.com");

        assertEquals(1L, user.getId());
        assertEquals("Santoshi", user.getName());
        assertEquals("santoshi@example.com", user.getEmail());
    }

    @Test
    void testAllArgsConstructor() {
        User user = new User(2L, "John", "john@example.com");

        assertEquals(2L, user.getId());
        assertEquals("John", user.getName());
        assertEquals("john@example.com", user.getEmail());
    }

    @Test
    void testToString() {
        User user = new User(3L, "Alice", "alice@example.com");
        String str = user.toString();
        assertTrue(str.contains("Alice"));
        assertTrue(str.contains("alice@example.com"));
    }

    @Test
    void testEqualsAndHashCode() {
        User user1 = new User(4L, "Bob", "bob@example.com");
        User user2 = new User(4L, "Bob", "bob@example.com");
        User user3 = new User(5L, "Charlie", "charlie@example.com");

        assertEquals(user1, user2);
        assertNotEquals(user1, user3);

        assertEquals(user1.hashCode(), user2.hashCode());
        assertNotEquals(user1.hashCode(), user3.hashCode());
    }
}
