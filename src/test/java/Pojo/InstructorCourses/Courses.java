package Pojo.InstructorCourses;


import java.util.List;

public class Courses {


    private List<Course> webAutomation;
    private List<Course> api;
    private List<Course> mobile;

    public List<Course> getWebAutomation() {
        return webAutomation;
    }

    public void setWebAutomation(List<Course> webAutomation) {
        this.webAutomation = webAutomation;
    }

    public List<Course> getApi() {
        return api;
    }

    public void setApi(List<Course> api) {
        this.api = api;
    }

    public List<Course> getMobile() {
        return mobile;
    }

    public void setMobile(List<Course> mobile) {
        this.mobile = mobile;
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
