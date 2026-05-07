package org.example.service;

import org.example.entity.User;
import org.example.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class UserServiceTest {
/*Write JUnit test cases for UserService using Mockito to test:
When user is found by ID
When user is not found
Verify that save method is called properly*/
@Mock
UserRepository userRepository;
    @InjectMocks
    UserService userService;
    @BeforeEach
    void setup(){ MockitoAnnotations.openMocks(this);
        User mockUser = new User(1, "Alice");
        when(userRepository.findById(1)).thenReturn(mockUser);
        when(userRepository.findById(2)).thenReturn(mockUser);
        when(userRepository.findById(3)).thenReturn(null); }

    @Test
    void testGetUserName_UserFound() {
        String result = userService.getUserName(2);

        assertEquals("Alice", result);
        verify(userRepository).findById(2);
    }
    @Test
    void testGetUserName_UserNotFound() {
        String result = userService.getUserName(3);

        assertEquals("User not found", result);
        verify(userRepository).findById(3);
    }
    @Test
    void testSaveUser() {
        User newUser = new User(2, "Bob");

        userService.saveUser(newUser);

        verify(userRepository).save(newUser);
    }
}