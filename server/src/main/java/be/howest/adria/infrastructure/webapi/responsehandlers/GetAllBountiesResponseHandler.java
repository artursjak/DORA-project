package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.infrastructure.webapi.presenters.GetAllBountiesResponse;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

public class GetAllBountiesResponseHandler implements ResponseHandler<GetAllBountiesResponse> {
    private final RoutingContext ctx;

    public GetAllBountiesResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(GetAllBountiesResponse response) {
        ApiResult.ok(ctx, response);
    }
}
