package Pojo.InstructorCourses;


public class Course {


    private String courseTitle;
    private String price;

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getCourseTitle() {
        return courseTitle;
    }

    public void setCourseTitle(String courseTitle) {
        this.courseTitle = courseTitle;
    }

}

//Sample:
//{
//        "instructor": "RahulShetty",
//        "url": "rahulshettycademy.com",
//        "services": "projectSupport",
//        "expertise": "Automation",
//        "courses": {
//        "webAutomation": [
//        {
//        "courseTitle": "Selenium Webdriver Java",
//        "price": "50"
//        },
//        {
//        "courseTitle": "Cypress",
//        "price": "40"
//        },
//        {
//        "courseTitle": "Protractor",
//        "price": "40"
//        }
//        ],
//        "api": [
//        {
//        "courseTitle": "Rest Assured Automation using Java",
//        "price": "50"
//        },
//        {
//        "courseTitle": "SoapUI Webservices testing",
//        "price": "40"
//        }
//        ],
//        "mobile": [
//        {
//        "courseTitle": "Appium-Mobile Automation using Java",
//        "price": "50"
//        }
//        ]
//        },
//        "linkedIn": "https://www.linkedin.com/in/rahul-shetty-trainer/"
//        }
