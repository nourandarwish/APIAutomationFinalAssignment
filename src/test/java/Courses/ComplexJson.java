package Courses;

import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static Commons.Utils.rawToJson;
import static Payloads.CoursesPayload.getCoursesDetails;
import static org.testng.Assert.assertEquals;

public class ComplexJson {

    @Test
            public void complexJsonTest()
    {

        JsonPath js = rawToJson(getCoursesDetails());

        // 1. Print number of courses
        int courseCount = js.getInt("courses.size()");
        System.out.println("Courses: " + courseCount);
        assertEquals(courseCount, 3, "Course count does not match expected value");

        // 2. Print the purchaseAmount
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        System.out.println("Purchase Amount: " + purchaseAmount);

        // 3. Print first course title
        String expectedCourseTitle = "Selenium Python";
        String firstCourseTitle = js.getString("courses[0].title");
        //System.out.println("FirstCourseTitle: " + firstCourseTitle);
        assertEquals(firstCourseTitle, expectedCourseTitle, "Course title does not match expected value");

        // 4. Print all course title and their respective prices. Loop  through courses array
        for(int i = 0 ; i < courseCount ; i++)
        {
//            String courseTitle = js.getString("courses["+i+"].title");
////            Object coursePrice = js.get("courses["+i+"].title");
//            int coursePrice = js.getInt("courses["+i+"].price");

            String base = "courses[" + i + "]";
            String courseTitle = js.getString(base + ".title");
            int coursePrice = js.getInt(base + ".price");

            System.out.println("Course Title is: " + courseTitle + " and its price is: " + coursePrice);

        }

        // 5. Print number of copies sold by RPA Course
        for(int i = 0 ; i < courseCount ; i++)
        {
            String courseTitle = js.getString("courses["+i+"].title");
            if(courseTitle.equals("RPA"))
            {
                int numOfCopies = js.getInt("courses["+i+"].copies");
                System.out.println("Number of RPA course copies: " + numOfCopies );
                break;
            }
        }

        // 6. Verify if Sum of all Course prices matches with Purchase Amount
        int verifyPurchaseAmount = 0;
        for(int i = 0 ; i < courseCount ; i++)
        {
//            int coursePrice = js.getInt("courses["+i+"].price");
//            int courseCopies = js.getInt("courses["+i+"].copies");
            String base = "courses[" + i + "]";
            int coursePrice = js.getInt(base + ".price");
            int courseCopies = js.getInt(base + ".copies");
            int temp = coursePrice * courseCopies;
            verifyPurchaseAmount += temp;

        }

        System.out.println("Purchase Amount: " + verifyPurchaseAmount );
        assertEquals(verifyPurchaseAmount, purchaseAmount, "Purchase Amount does not match expected value");

    }

}
