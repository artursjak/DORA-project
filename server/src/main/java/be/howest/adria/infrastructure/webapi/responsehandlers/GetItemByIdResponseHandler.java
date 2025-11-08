package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.domain.dora.Item;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

public class GetItemByIdResponseHandler implements ResponseHandler<Item> {
    private final RoutingContext ctx;

    public GetItemByIdResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(Item response) {
        ApiResult.ok(ctx, response);
    }
}
