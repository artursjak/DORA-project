package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.domain.dora.User;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;


public class GetUserDataResponseHandler implements ResponseHandler<User> {
    private final RoutingContext ctx;

    public GetUserDataResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(User response) {
        ApiResult.ok(ctx, response);
    }
}
