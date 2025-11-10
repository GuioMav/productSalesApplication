import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ProductSalesTest {

    @Test
    public void GetSalesOverLimit_ReturnsNumberOfSales() {
        int[][] testData = {
                {300, 150, 700},
                {250, 200, 600}
        };
        int salesLimit = 500;

        ProductSales productSales = new ProductSales(testData, salesLimit);

        int expected = 2; // 700 and 600 are over or equal to 500
        int actual = productSales.GetSalesOverLimit();

        assertEquals(expected, actual, "The number of sales over the limit should be 2");
    }

    @Test
    public void GetSalesUnderLimit_ReturnsNumberOfSales() {
        int[][] testData = {
                {300, 150, 700},
                {250, 200, 600}
        };
        int salesLimit = 500;

        ProductSales productSales = new ProductSales(testData, salesLimit);

        int expected = 4; // 300, 150, 250, 200 are below 500
        int actual = productSales.GetSalesUnderLimit();

        assertEquals(expected, actual, "The number of sales under the limit should be 4");
    }
}
