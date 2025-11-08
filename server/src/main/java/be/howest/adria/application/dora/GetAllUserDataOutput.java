package be.howest.adria.application.dora;

import be.howest.adria.domain.dora.User;

import java.util.List;

public class GetAllUserDataOutput {
    private final List<User> users;
    public GetAllUserDataOutput(List<User> users) {
        this.users = users;
    }
    public List<User> users() {
        return users;
    }
}
