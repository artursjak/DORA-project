package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.infrastructure.webapi.presenters.GetAllItemsResponse;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

public class GetAllItemsResponseHandler implements ResponseHandler<GetAllItemsResponse> {
    private final RoutingContext ctx;

    public GetAllItemsResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(GetAllItemsResponse response) {
        ApiResult.ok(ctx, response);
    }
}
