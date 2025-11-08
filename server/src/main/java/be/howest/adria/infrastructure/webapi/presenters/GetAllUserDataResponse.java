package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.domain.dora.User;

import java.util.List;

public class GetAllUserDataResponse {
    private final List<User> users;

    public GetAllUserDataResponse(List<User> users) {
        this.users = users;
    }

    public List<User> users() {
        return users;
    }

}
