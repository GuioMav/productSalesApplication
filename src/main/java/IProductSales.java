public interface IProductSales {
    int[][] GetProductSales();
    int GetTotalSales();
    double GetAverageSales();
    int GetSalesOverLimit();
    int GetSalesUnderLimit();
    int GetProductProcessed();
}
