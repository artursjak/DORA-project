package be.howest.adria.application.contracts.repositories;

import be.howest.adria.domain.dora.User;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface UserRepo {
    Optional<User> byId(UUID userId);
    void remove(User user);
    void save(User user);
    List<User> findAll();

    boolean adminCheck(UUID adminId);
}
