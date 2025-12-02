package resources.testdata;

import org.testng.annotations.DataProvider;

public class TestData {
    @DataProvider(name = "userSearchData")
    public Object[][] GetData() {
        Object[][] data = new Object[][]{
                {"Admin", "Admin", "Paul Collings", "Enabled"},
                {"Cassidy.Hope", "ESS", "Cassidy Hope", "Enabled"},
                {"Nina.Patel", "ESS", "Nina Patel", "Enabled"},
                {"Odis.Adalwin", "Admin", "Odis Adalwin", "Enabled"}
        };
        return data;
    }




}
