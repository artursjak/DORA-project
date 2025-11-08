package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.domain.dora.User;

public class GetUserDataResponse {
    public final User user;

    public GetUserDataResponse(User user) {
      this.user = user;
    }
}
