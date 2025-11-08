package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.domain.dora.User;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

import java.util.List;

public class GetAllUserDataResponseHandler implements ResponseHandler<List<User>> {
    private final RoutingContext ctx;


    public GetAllUserDataResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(List<User> response) {
        ApiResult.ok(ctx, response);
    }
}
