package be.howest.adria.main.factories;

import be.howest.adria.application.contracts.repositories.BountyRepo;
import be.howest.adria.application.dora.AddBounty;
import be.howest.adria.infrastructure.persistence.repositories.SqliteBountyRepo;
import be.howest.adria.application.contracts.repositories.ItemRepo;
import be.howest.adria.application.contracts.repositories.UserRepo;
import be.howest.adria.application.dora.AddItemToShop;
import be.howest.adria.application.dora.GetAllItems;
import be.howest.adria.application.dora.GetAllUserData;
import be.howest.adria.application.dora.GetItemById;
import be.howest.adria.application.dora.GetUserData;
import be.howest.adria.infrastructure.webapi.controllers.*;
import be.howest.adria.application.dora.*;
import be.howest.adria.application.contracts.repositories.FinancialRepo;
import be.howest.adria.infrastructure.persistence.repositories.SqliteItemRepo;
import be.howest.adria.infrastructure.persistence.repositories.SqliteFinancialRepo;
import be.howest.adria.infrastructure.persistence.repositories.SqliteUserRepo;
import be.howest.adria.infrastructure.shared.contracts.Controller;
import be.howest.adria.infrastructure.webapi.presenters.*;
import be.howest.adria.infrastructure.webapi.presenters.AddBountyPresenter;
import be.howest.adria.infrastructure.webapi.responsehandlers.AddBountyResponseHandler;
import be.howest.adria.infrastructure.webapi.presenters.AddItemToShopPresenter;
import be.howest.adria.infrastructure.webapi.presenters.GetUserDataPresenter;
import be.howest.adria.infrastructure.webapi.presenters.GetAllUserDataPresenter;
import be.howest.adria.infrastructure.webapi.presenters.GetAllItemsPresenter;
import be.howest.adria.infrastructure.webapi.presenters.GetItemByIdPresenter;
import be.howest.adria.infrastructure.webapi.presenters.PurchaseItemPresenter;
import be.howest.adria.infrastructure.webapi.responsehandlers.AddItemToShopResponseHandler;
import be.howest.adria.infrastructure.webapi.responsehandlers.GetAllItemsResponseHandler;
import be.howest.adria.infrastructure.webapi.responsehandlers.GetItemByIdResponseHandler;
import be.howest.adria.infrastructure.webapi.responsehandlers.PurchaseItemResponseHandler;
import be.howest.adria.infrastructure.webapi.responsehandlers.*;
import be.howest.adria.infrastructure.webapi.shared.Request;
import io.vertx.ext.web.RoutingContext;

public class WebApiControllerFactory {
    private static final WebApiControllerFactory instance = new WebApiControllerFactory();
    private final BountyRepo bountyRepo = SqliteBountyRepo.instance();
    private final ItemRepo itemRepo = SqliteItemRepo.instance();
    private final UserRepo userRepo = SqliteUserRepo.instance();
    private final FinancialRepo financialRepo = SqliteFinancialRepo.instance();


    public static WebApiControllerFactory instance() {
        return instance;
    }

    private WebApiControllerFactory() {}

    public Controller<Request> createController(String operationId, RoutingContext ctx) {
        switch (operationId) {
            case "addItem":
                return createAddItemToShopController(ctx);
            case "getUserById" :
                return createGetUserDataController(ctx);
            case "getAllUsers":
                return createGetAllUserDataController(ctx);
            case "getItems":
                return createGetAllItemsController(ctx);
            case "getItemById":
                return createGetItemByIdController(ctx);
            case "buyItem":
                return createPurchaseItemController(ctx);
            case "updateItem":
                return createEditItemInShopController();
            case "claimBounty":
                return createClaimBountyController();
            case "approveBounty":
                return createApproveBountyController();
            case "editBounty":
                return createEditBountyController();
            case "myOperationIdinWebapi.yaml":
                // build and return the controller
                return null;
            case "deleteItem":
                return createDeleteItemController();
            case "deleteBounty":
                return createDeleteBountyController();
            case "addBounty":
                return createAddBountyController(ctx);
            case "sellItem":
                return createSellItemController(ctx);
            case "getBounties":
                return createGetAllBountiesController(ctx);
                case "getBountyById":
                    return createGetBountyByIdController(ctx);
            default:
                throw new IllegalArgumentException("Unknown operationId: " + operationId);
        }
    }

    private Controller<Request> createApproveBountyController() {
        ApproveBounty useCase = new ApproveBounty(userRepo, bountyRepo);

        return new ApproveBountyController(useCase);
    }

    private Controller<Request> createClaimBountyController() {
        ClaimBounty useCase = new ClaimBounty(userRepo, bountyRepo);

        return new ClaimBountyController(useCase);
    }

    private Controller<Request> createGetBountyByIdController(RoutingContext ctx) {
        GetBountyByIdResponseHandler responseHandler = new GetBountyByIdResponseHandler(ctx);
        GetBountyByIdPresenter presenter = new GetBountyByIdPresenter(responseHandler);
        GetBountyById useCase = new GetBountyById(bountyRepo, presenter);

        return new GetBountyByIdController(useCase);
    }

    private Controller<Request> createDeleteBountyController() {
        DeleteBounty useCase = new DeleteBounty(bountyRepo, userRepo);

        return new DeleteBountyController(useCase);
    }

    private Controller<Request> createDeleteItemController() {
        DeleteItem useCase = new DeleteItem(itemRepo, userRepo);

        return new DeleteItemController(useCase);
    }

    private Controller<Request> createPurchaseItemController(RoutingContext ctx) {
        PurchaseItemResponseHandler responseHandler = new PurchaseItemResponseHandler(ctx);
        PurchaseItemPresenter outputPort = new PurchaseItemPresenter(responseHandler);
        PurchaseItem useCase = new PurchaseItem(financialRepo, outputPort);
        return new PurchaseItemController(useCase);

    }

    private Controller<Request> createGetAllUserDataController(RoutingContext ctx) {
        GetAllUserDataResponseHandler responseHandler = new GetAllUserDataResponseHandler(ctx);
        GetAllUserDataPresenter presenter = new GetAllUserDataPresenter(responseHandler);
        GetAllUserData useCase = new GetAllUserData(userRepo, presenter);

        return new GetAllUserDataController(useCase);
    }

    private Controller<Request> createGetUserDataController(RoutingContext ctx) {
        GetUserDataResponseHandler responseHandler = new GetUserDataResponseHandler(ctx);
        GetUserDataPresenter presenter = new GetUserDataPresenter(responseHandler);
        GetUserData useCase = new GetUserData(userRepo, presenter);

        return new GetUserDataController(useCase);
    }

    private Controller<Request> createEditItemInShopController() {
        EditItemInShop useCase = new EditItemInShop(itemRepo, userRepo);
        return new EditItemInShopController(useCase);
    }

    private Controller<Request> createEditBountyController() {
        EditBounty useCase = new EditBounty(bountyRepo, userRepo);
        return new EditBountyController(useCase);
    }
    private Controller<Request> createGetAllItemsController(RoutingContext ctx) {
        GetAllItemsResponseHandler responseHandler = new GetAllItemsResponseHandler(ctx);
        GetAllItemsPresenter presenter = new GetAllItemsPresenter(responseHandler);
        GetAllItems useCase = new GetAllItems(itemRepo, presenter);

        return new GetAllItemsController(useCase);
    }

    private Controller<Request> createGetAllBountiesController(RoutingContext ctx) {
        GetAllBountiesResponseHandler responseHandler = new GetAllBountiesResponseHandler(ctx);
        GetAllBountiesPresenter presenter = new GetAllBountiesPresenter(responseHandler);
        GetAllBounties useCase = new GetAllBounties(bountyRepo, presenter);

        return new GetAllBountiesController(useCase);
    }

    private Controller<Request> createAddItemToShopController(RoutingContext ctx) {
        AddItemToShopResponseHandler responseHandler = new AddItemToShopResponseHandler(ctx);
        AddItemToShopPresenter presenter = new AddItemToShopPresenter(responseHandler);
        AddItemToShop useCase = new AddItemToShop(itemRepo, userRepo, presenter);

        return new AddItemToShopController(useCase);
    }

    private GetItemByIdController createGetItemByIdController(RoutingContext ctx) {
        GetItemByIdResponseHandler responseHandler = new GetItemByIdResponseHandler(ctx);
        GetItemByIdPresenter outputPort = new GetItemByIdPresenter(responseHandler);
        GetItemById useCase = new GetItemById(outputPort, itemRepo);

        return new GetItemByIdController(useCase);
    }

    private AddBountyController createAddBountyController(RoutingContext ctx) {
        AddBountyResponseHandler responseHandler = new AddBountyResponseHandler(ctx);
        AddBountyPresenter outputPort = new AddBountyPresenter(responseHandler);
        AddBounty useCase = new AddBounty(bountyRepo, outputPort);

        return new AddBountyController(useCase);
    }

    private Controller<Request> createSellItemController(RoutingContext ctx) {
        SellItemResponseHandler responseHandler = new SellItemResponseHandler(ctx);
        SellItemPresenter outputPort = new SellItemPresenter(responseHandler);
        SellItem useCase = new SellItem(financialRepo, outputPort);
        return new SellItemController(useCase);

    }
}
