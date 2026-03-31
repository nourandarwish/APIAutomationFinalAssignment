package Library;

public class LibraryPayloads {

    public static String addBookRequestBody(String courseName, String aisle)
    {
        return "{\n" +
                "\"name\":\"" + courseName + "\",\n" +
                "\"isbn\":\" route \",\n" +
                "\"aisle\":\"" + aisle + "\",\n" +
                "\"author\":\" John Doe \"\n" +
                "}";
    }
}

// {

// "name":"Learn Rest with Java",
// "isbn":"+isbn+",
// "aisle":"+aisle+",
// "author":"John Doe"
// }
