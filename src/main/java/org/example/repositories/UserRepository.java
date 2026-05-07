package org.example.repositories;

import org.example.entity.User;

public interface UserRepository {
    User findById(int id);
    void save(User user);
}
