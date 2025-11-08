package be.howest.adria.infrastructure.webapi.presenters;


import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.GetUserDataOutput;
import be.howest.adria.domain.dora.User;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

public class GetUserDataPresenter implements OutputPort<GetUserDataOutput> {
    private final ResponseHandler<User> responseHandler;

    public GetUserDataPresenter(ResponseHandler<User> responseHandler) {
        this.responseHandler = responseHandler;
    }


    @Override
    public void present(GetUserDataOutput data) {
        GetUserDataResponse response = new GetUserDataResponse(data.user);

        responseHandler.handle(response.user);
    }
}
