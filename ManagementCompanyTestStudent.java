import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ManagementCompanyTestStudent {

    private ManagementCompany company;
    private Property prop1, prop2, prop3, prop4, prop5, propOverlap, propOutside;

    @BeforeEach
    void setUp() {
        company = new ManagementCompany("MainCompany", "111222333", 10.0);

        prop1 = new Property("PropertyOne", "CityA", 2000.0, "OwnerA", 1, 1, 2, 2);
        prop2 = new Property("PropertyTwo", "CityB", 2500.0, "OwnerB", 4, 1, 2, 2);
        prop3 = new Property("PropertyThree", "CityC", 3000.0, "OwnerC", 1, 4, 2, 2);
        prop4 = new Property("PropertyFour", "CityD", 1800.0, "OwnerD", 4, 4, 2, 2);
        prop5 = new Property("PropertyFive", "CityE", 3200.0, "OwnerE", 7, 1, 2, 2);

        propOverlap = new Property("OverlapProperty", "CityX", 2200.0, "OwnerX", 1, 1, 2, 2);
        propOutside = new Property("OutsideProperty", "CityY", 1500.0, "OwnerY", 9, 9, 3, 3);
    }

    // ---------- Constructors ----------
    @Test
    @DisplayName("Default constructor sets plot 0,0,10,10 and empty state")
    void defaultCtor() {
        ManagementCompany def = new ManagementCompany();
        assertEquals(0, def.getPropertiesCount());
        assertEquals(10, def.getPlot().getWidth());
        assertEquals(10, def.getPlot().getDepth());
        assertEquals(0.0, def.getMgmFeePer());
    }

    @Test
    @DisplayName("Full constructor with custom plot works")
    void fullCtorWithPlot() {
        ManagementCompany c = new ManagementCompany("DemoCompany", "999888777", 7.5, 2, 2, 6, 6);
        assertEquals("DemoCompany", c.getName());
        assertEquals("999888777", c.getTaxID());
        assertEquals(7.5, c.getMgmFeePer());
        assertEquals(2, c.getPlot().getX());
        assertEquals(6, c.getPlot().getWidth());
        assertEquals(6, c.getPlot().getDepth());
    }

    @Test
    @DisplayName("Copy constructor performs deep copy of properties")
    void copyCtorDeepCopy() {
        company.addProperty(prop1);
        company.addProperty(prop2);

        ManagementCompany copy = new ManagementCompany(company);
        assertEquals(company.getPropertiesCount(), copy.getPropertiesCount());
        Property removed = company.removeLastProperty();
        assertNotNull(removed);
        assertEquals(1, company.getPropertiesCount());
        assertEquals(2, copy.getPropertiesCount());
    }

    // ---------- addProperty ----------
    @Test
    @DisplayName("addProperty(object) returns index and stores a copy")
    void addPropertyObject_success() {
        int idx = company.addProperty(prop1);
        assertEquals(0, idx);
        assertEquals(1, company.getPropertiesCount());
        assertEquals(prop1.getRentAmount(), company.getHighestRentProperty().getRentAmount());
    }

    @Test
    @DisplayName("addProperty(null) -> -2")
    void addProperty_null() {
        assertEquals(-2, company.addProperty((Property) null));
    }

    @Test
    @DisplayName("addProperty outside company plot -> -3")
    void addProperty_outside() {
        assertEquals(-3, company.addProperty(propOutside));
    }

    @Test
    @DisplayName("addProperty overlap with existing -> -4")
    void addProperty_overlap() {
        assertEquals(0, company.addProperty(prop1));
        assertEquals(-4, company.addProperty(propOverlap));
    }

    @Test
    @DisplayName("addProperty when array full -> -1")
    void addProperty_full() {
        assertEquals(0, company.addProperty(prop1));
        assertEquals(1, company.addProperty(prop2));
        assertEquals(2, company.addProperty(prop3));
        assertEquals(3, company.addProperty(prop4));
        assertEquals(4, company.addProperty(prop5));
        assertTrue(company.isPropertiesFull());
        Property extra = new Property("ExtraProperty", "CityZ", 1000.0, "OwnerZ", 7, 4, 2, 2);
        assertEquals(-1, company.addProperty(extra));
    }

    @Test
    @DisplayName("addProperty(name,city,rent,owner) delegates properly")
    void addProperty_overload_noPlot() {
        int idx = company.addProperty("BasicProperty", "SimpleCity", 1234.5, "BasicOwner");
        assertEquals(0, idx);
        assertEquals(1, company.getPropertiesCount());
    }

    @Test
    @DisplayName("addProperty(name,city,rent,owner,x,y,w,d) delegates properly")
    void addProperty_overload_withPlot() {
        int idx = company.addProperty("PlotProperty", "AnotherCity", 1500.0, "PlotOwner", 1, 7, 2, 2);
        assertEquals(0, idx);
        assertEquals(1, company.getPropertiesCount());
    }

    // ---------- Totals / Highest ----------
    @Test
    @DisplayName("getTotalRent sums all rents")
    void getTotalRent() {
        company.addProperty(prop1); // 2000
        company.addProperty(prop2); // 2500
        company.addProperty(prop3); // 3000
        assertEquals(2000 + 2500 + 3000, company.getTotalRent(), 0.0001);
    }

    @Test
    @DisplayName("getHighestRentProperty returns property with max rent")
    void getHighestRentProperty() {
        company.addProperty(prop1);
        company.addProperty(prop2);
        company.addProperty(prop3); // highest = 3000
        assertEquals(3000.0, company.getHighestRentProperty().getRentAmount());
        assertEquals("PropertyThree", company.getHighestRentProperty().getPropertyName());
    }

    // ---------- Remove / Count / Capacity ----------
    @Test
    @DisplayName("removeLastProperty removes last and returns it")
    void removeLastProperty() {
        company.addProperty(prop1);
        company.addProperty(prop2);
        Property removed = company.removeLastProperty();
        assertNotNull(removed);
        assertEquals("PropertyTwo", removed.getPropertyName());
        assertEquals(1, company.getPropertiesCount());
    }

    @Test
    @DisplayName("isPropertiesFull and getPropertiesCount behave correctly")
    void capacityAndCount() {
        assertFalse(company.isPropertiesFull());
        assertEquals(0, company.getPropertiesCount());
        company.addProperty(prop1);
        company.addProperty(prop2);
        assertEquals(2, company.getPropertiesCount());
        assertFalse(company.isPropertiesFull());
    }

    // ---------- Fee validation ----------
    @Test
    @DisplayName("isManagementFeeValid true only for 0..100")
    void feeValidation() {
        assertTrue(company.isManagementFeeValid()); 
        ManagementCompany invalidLow = new ManagementCompany("Low", "A", -1);
        assertFalse(invalidLow.isManagementFeeValid());
        ManagementCompany invalidHigh = new ManagementCompany("High", "B", 150);
        assertFalse(invalidHigh.isManagementFeeValid());
    }

    // ---------- toString ----------
    @Test
    @DisplayName("toString lists properties and shows formatted total fee")
    void toStringFormat() {
        company.addProperty(prop1);
        company.addProperty(prop2);
        String result = company.toString();
        assertTrue(result.contains("List of the properties for MainCompany, taxID: 111222333"));
        assertTrue(result.contains("PropertyOne,CityA,OwnerA,2000.0"));
        assertTrue(result.contains("PropertyTwo,CityB,OwnerB,2500.0"));
        double expectedFee = (2000 + 2500) * (10.0 / 100.0);
        assertTrue(result.contains(String.format("total management Fee: %.2f", expectedFee)));
    }
}
