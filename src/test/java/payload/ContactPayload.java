package payload;

public class ContactPayload {

    public static String createContact() {

        return """

                {
                  "firstName":"Rahul",
                  "lastName":"Sharma",
                  "birthdate":"1993-02-15",
                  "email":"rahul@gmail.com",
                  "phone":"9876543210",
                  "street1":"MG Road",
                  "street2":"Near Mall",
                  "city":"Pune",
                  "stateProvince":"MH",
                  "postalCode":"411001",
                  "country":"India"
                }

                """;

    }

}