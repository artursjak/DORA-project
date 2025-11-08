package be.howest.adria.infrastructure.webapi.responsehandlers;

import be.howest.adria.domain.dora.Bounty;
import be.howest.adria.infrastructure.webapi.shared.ApiResult;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;
import io.vertx.ext.web.RoutingContext;

public class GetBountyByIdResponseHandler  implements ResponseHandler<Bounty> {
    private final RoutingContext ctx;

    public GetBountyByIdResponseHandler(RoutingContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void handle(Bounty response) {
        ApiResult.ok(ctx, response);
    }
}
