


import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class SecondApiProgram
{
    @Test
    public void BookApiValidation()
    {
        RestAssured.baseURI="http://216.10.245.166";

        String Book =        given().log().all().header("Content-Type","application/json")
                              .body(InputPayloads.BookDetails("Java Selenium","123","Puni"))


                            .when().post("Library/Addbook.php")
            .then().log().all()
            .assertThat().statusCode(200)
            .body("Msg",equalTo("successfully added")).extract().asString();

        System.out.println(Book);
        JsonPath js = new JsonPath(Book);
     String BookId  = js.getString("ID");
     String Message = js.getString("Msg");

        System.out.println(BookId);
        System.out.println(Message);

        System.out.println("Successfully added Book ==============================================>");
        //Deleting the book

       String DeleteResponse =  given().log().all().header("Content-Type","application/json")
                .body(InputPayloads.DeleteBook(BookId))

                .when().delete("/Library/DeleteBook.php")
                .then().log().all()
                .assertThat().statusCode(200)
                .body("msg",equalTo("book is successfully deleted")).extract().asString();

        System.out.println("deleting respose code from Api "+DeleteResponse);
        System.out.println("Deleted book successfully ===============================================>");

        //After deleting calling the Book Using now BookId

       String GetBookAfterDelete =  given().log().all().header("Content-Type","application/json")
                .queryParam("ID",BookId)
                .when().get("/Library/GetBook.php")
                .then().log().all()
                .assertThat().statusCode(404)
                .body("msg",equalTo("The book by requested bookid / author name does not exists!")).extract().asString();

        System.out.println(GetBookAfterDelete);

    }
}
