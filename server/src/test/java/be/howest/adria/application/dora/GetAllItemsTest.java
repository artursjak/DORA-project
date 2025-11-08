package be.howest.adria.application.dora;

import be.howest.adria.application.shared.MockGetAllItemsOutputPort;
import be.howest.adria.application.shared.MockItemRepo;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GetAllItemsTest {

    @Test
    void getAllItems_givesAllItems (){
        MockItemRepo mockItemRepo = new MockItemRepo();
        MockGetAllItemsOutputPort mockGetAllItemsOutputPort = new MockGetAllItemsOutputPort();
        GetAllItems getAllItems = new GetAllItems(mockItemRepo, mockGetAllItemsOutputPort);

        getAllItems.execute(new NoInput());
        assertNotNull(mockGetAllItemsOutputPort.getOutput());

    }
}
