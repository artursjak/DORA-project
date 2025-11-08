package be.howest.adria.application.shared;

import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.domain.dora.User;
import be.howest.adria.domain.exceptions.DoraException;

import java.util.*;

public class MockUserRepo implements UserRepo {

    private final List<User> userList;

    public MockUserRepo() {
        userList = new ArrayList<>();
    }

    @Override
    public Optional<User> byId(UUID userId) {
        return userList.stream().filter(item -> item.id().equals(userId)).findFirst();
    }

    @Override
    public void remove(User user) {
        userList.remove(user);
    }

    @Override
    public void save(User user) {
        userList.add(user);
    }


    @Override
    public List<User> findAll() {
        return userList;
    }

    @Override
    public boolean adminCheck(UUID adminId) {
        User admin = byId(adminId).orElseThrow(() -> new DoraException("user not found"));
        return admin.isAdmin();
    }


}
