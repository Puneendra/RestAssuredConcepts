public class InputPayloads
{
    public static String BookDetails(String name,String isbn,String author)
    {
        String Payload = "{\n" +
                "\n" +
                "\"name\":\""+name+"\",\n" +
                "\"isbn\":\""+isbn+"\",\n" +
                "\"aisle\":\"8146\",\n" +
                "\"author\":\""+author+"\"\n" +
                "}\n";

                return Payload;
    }


    public static String DeleteBook(String id)
    {

        String DeleteBody = "{\n" +
                " \n" +
                "\"ID\" : \""+id+"\"\n" +
                " \n" +
                "}\n";
        return DeleteBody;
    }


}
