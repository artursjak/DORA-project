package be.howest.adria.infrastructure.webapi.presenters;

import be.howest.adria.application.contracts.usecases.OutputPort;
import be.howest.adria.application.dora.GetAllUserDataOutput;
import be.howest.adria.domain.dora.User;
import be.howest.adria.infrastructure.webapi.shared.ResponseHandler;

import java.util.List;


public class GetAllUserDataPresenter implements OutputPort<GetAllUserDataOutput> {
    private final ResponseHandler<List<User>> responseHandler;

    public GetAllUserDataPresenter(ResponseHandler<List<User>> responseHandler) {
        this.responseHandler = responseHandler;
    }


    @Override
    public void present(GetAllUserDataOutput data) {
        GetAllUserDataResponse response = new GetAllUserDataResponse(data.users());
        responseHandler.handle(response.users());
    }
}
