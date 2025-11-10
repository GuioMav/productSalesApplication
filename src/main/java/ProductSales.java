public class ProductSales implements IProductSales {
    private int[][] salesData;
    private final int SALES_LIMIT;

    public ProductSales(int[][] salesData, int salesLimit) {
        this.salesData = salesData;
        this.SALES_LIMIT = salesLimit;
    }

    @Override
    public int[][] GetProductSales() {
        return salesData;
    }

    @Override
    public int GetTotalSales() {
        int total = 0;
        for (int[] yearSales : salesData) {
            for (int sale : yearSales) {
                total += sale;
            }
        }
        return total;
    }

    @Override
    public double GetAverageSales() {
        int total = 0;
        int count = 0;
        for (int[] yearSales : salesData) {
            for (int sale : yearSales) {
                total += sale;
                count++;
            }
        }
        return count == 0 ? 0 : (double) total / count;
    }

    @Override
    public int GetSalesOverLimit() {
        int count = 0;
        for (int[] yearSales : salesData) {
            for (int sale : yearSales) {
                if (sale >= SALES_LIMIT) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public int GetSalesUnderLimit() {
        int count = 0;
        for (int[] yearSales : salesData) {
            for (int sale : yearSales) {
                if (sale < SALES_LIMIT) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public int GetProductProcessed() {
        return salesData.length;
    }
}
