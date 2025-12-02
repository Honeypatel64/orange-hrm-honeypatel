package resources.testdata;

import org.testng.annotations.DataProvider;

public class LoginDataProvider {


        @DataProvider(name = "invalidLoginData")
        public Object[][] getInvalidLoginData() {
            Object[][] data = new Object[][]{
                    {"", "test123", "Required"},
                    {"test123@gmail.com", "", "Required"},
                    {"test123", "test123", "Required"},
                    {"test123@gmail.com", "test123", "Invalid credentials"}
            };
            return data;

        }
    }

