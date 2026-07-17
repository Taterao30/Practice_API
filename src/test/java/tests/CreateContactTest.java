package tests;
import org.testng.annotations.Test;

import Base.BaseAPI;
import Base.BaseTest;
import endpoints.ContactEndpoints;
import io.restassured.response.Response;
import payload.ContactPayload;
import utils.TokenManager;

public class CreateContactTest extends BaseTest {

	//Post Request
    @Test(priority=1)

    public void createContact() {

        BaseAPI api=new BaseAPI();

        Response response=api.post(

                ContactEndpoints.CONTACT,

                ContactPayload.createContact(),

                TokenManager.getToken()

        );

        response.prettyPrint();

    }
    
    //Get Request
    @Test(priority=2)

    public void getAllContacts(){

        BaseAPI api=new BaseAPI();

        Response response=api.get(

                ContactEndpoints.CONTACT,

                TokenManager.getToken()

        );

        response.prettyPrint();

    }
    
    //Put Request
    
    @Test(priority = 3)

    public void updateContact(){

        BaseAPI api=new BaseAPI();

        Response response=api.put(

                ContactEndpoints.CONTACT_BY_ID,

                "6a521c5da8597e00150b0c7e",

                ContactPayload.createContact(),

                TokenManager.getToken()

        );

    }
    //Patch Request
    
    @Test(priority = 4)

    public void patchContact(){

        BaseAPI api=new BaseAPI();

        Response response=api.patch(

                ContactEndpoints.CONTACT_BY_ID,

                "6a521c5da8597e00150b0c7e",

                """
                {
                  "firstName":"Updated"
                }
                """,

                TokenManager.getToken()

        );

    }
    //Delete Request
    
    @Test(priority = 5)

    public void deleteContact(){

        BaseAPI api=new BaseAPI();

        Response response=api.delete(

                ContactEndpoints.CONTACT_BY_ID,

                "6a521c5da8597e00150b0c7e",

                TokenManager.getToken()

        );

    }

}