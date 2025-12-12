package es.merlinsoftware;

import static org.junit.Assert.assertTrue;

import es.merlinsoftware.pojo.ProductSales;
import es.merlinsoftware.pojo.ProductStock;
import org.junit.Assert;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

public class SortingScoresTest {
    @Test
    public void testHappyPath() {
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 10000.0));
        productSales.add(new ProductSales(2L, 50000.0));
        productSales.add(new ProductSales(3L, 100000.0));
        productSales.add(new ProductSales(4L, 75000.0));


        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 100000L));
        productStock.add(new ProductStock(2L, 400000L));
        productStock.add(new ProductStock(3L, 200000L));
        productStock.add(new ProductStock(4L, 300000L));


        Long[] expectedResult = {2L, 4L, 3L, 1L};

        Assert.assertArrayEquals(Solution.sortProductsByScores(50, 50, productStock, productSales).toArray(),
                expectedResult);
    }

    @Test
    public void testProductsWithoutSales() {
        // Productos con stock pero sin ventas registradas
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 50000.0));
        
        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 100000L));
        productStock.add(new ProductStock(2L, 200000L)); // Sin ventas
        productStock.add(new ProductStock(3L, 50000L)); // Sin ventas
        
        List<Long> result = Solution.sortProductsByScores(50, 50, productStock, productSales);
        
        // Producto 2: 200000*50 = 10M (mayor score)
        // Producto 1: 100000*50 + 50000*50 = 5M + 2.5M = 7.5M
        // Producto 3: 50000*50 = 2.5M (menor score)
        Assert.assertEquals(3, result.size());
        Assert.assertEquals(Long.valueOf(2L), result.get(0));
        Assert.assertEquals(Long.valueOf(1L), result.get(1));
        Assert.assertEquals(Long.valueOf(3L), result.get(2));
    }
    
    @Test
    public void testProductsWithoutStock() {
        // Productos con ventas pero sin stock disponible
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 50000.0));
        productSales.add(new ProductSales(2L, 100000.0)); // Sin stock
        productSales.add(new ProductSales(3L, 75000.0));  // Sin stock
        
        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 100000L));
        
        List<Long> result = Solution.sortProductsByScores(50, 50, productStock, productSales);
        
        // Producto 1 tiene stock y ventas, 2 solo ventas altas, 3 solo ventas medias
        Assert.assertEquals(3, result.size());
        Assert.assertEquals(Long.valueOf(1L), result.get(0)); // 100000*50 + 50000*50 = 7.5M
        Assert.assertEquals(Long.valueOf(2L), result.get(1)); // 100000*50 = 5M
        Assert.assertEquals(Long.valueOf(3L), result.get(2)); // 75000*50 = 3.75M
    }
    
    @Test
    public void testProductsWithZeroStockAndSales() {
        // Productos que existen pero con valores cero
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 0.0));
        productSales.add(new ProductSales(2L, 50000.0));
        
        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 0L));
        productStock.add(new ProductStock(2L, 100000L));
        productStock.add(new ProductStock(3L, 0L)); // Stock cero, sin ventas
        
        List<Long> result = Solution.sortProductsByScores(50, 50, productStock, productSales);
        
        // Producto 2 tiene valores, productos 1 y 3 tienen score 0
        Assert.assertEquals(3, result.size());
        Assert.assertEquals(Long.valueOf(2L), result.get(0));
        // Los productos con score 0 pueden estar en cualquier orden
        assertTrue(result.contains(1L));
        assertTrue(result.contains(3L));
    }
    
    @Test
    public void testProductsInOnlyOneList() {
        // Algunos productos solo en stock, otros solo en ventas
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 100000.0));
        productSales.add(new ProductSales(2L, 50000.0));
        
        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(3L, 200000L));
        productStock.add(new ProductStock(4L, 150000L));
        
        List<Long> result = Solution.sortProductsByScores(50, 50, productStock, productSales);
        
        // Todos los productos deben aparecer en el resultado
        Assert.assertEquals(4, result.size());
        Assert.assertEquals(Long.valueOf(3L), result.get(0)); // 200000*50 = 10M
        Assert.assertEquals(Long.valueOf(4L), result.get(1)); // 150000*50 = 7.5M
        Assert.assertEquals(Long.valueOf(1L), result.get(2)); // 100000*50 = 5M
        Assert.assertEquals(Long.valueOf(2L), result.get(3)); // 50000*50 = 2.5M
    }
    
    @Test
    public void testEmptyLists() {
        // Ambas listas vacías
        List<ProductSales> productSales = new ArrayList<>();
        List<ProductStock> productStock = new ArrayList<>();
        
        List<Long> result = Solution.sortProductsByScores(50, 50, productStock, productSales);
        
        Assert.assertEquals(0, result.size());
    }
    
    @Test
    public void testOnlyStockListEmpty() {
        // Solo la lista de stock está vacía
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 50000.0));
        productSales.add(new ProductSales(2L, 100000.0));
        
        List<ProductStock> productStock = new ArrayList<>();
        
        List<Long> result = Solution.sortProductsByScores(50, 50, productStock, productSales);
        
        Assert.assertEquals(2, result.size());
        Assert.assertEquals(Long.valueOf(2L), result.get(0));
        Assert.assertEquals(Long.valueOf(1L), result.get(1));
    }
    
    @Test
    public void testOnlySalesListEmpty() {
        // Solo la lista de ventas está vacía
        List<ProductSales> productSales = new ArrayList<>();
        
        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 100000L));
        productStock.add(new ProductStock(2L, 200000L));
        
        List<Long> result = Solution.sortProductsByScores(50, 50, productStock, productSales);
        
        Assert.assertEquals(2, result.size());
        Assert.assertEquals(Long.valueOf(2L), result.get(0));
        Assert.assertEquals(Long.valueOf(1L), result.get(1));
    }
    
    @Test
    public void testProductsWithSameScore() {
        // Productos con el mismo stock y ventas (mismo score)
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 50000.0));
        productSales.add(new ProductSales(2L, 50000.0));
        productSales.add(new ProductSales(3L, 100000.0));
        
        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 100000L));
        productStock.add(new ProductStock(2L, 100000L));
        productStock.add(new ProductStock(3L, 50000L));
        
        List<Long> result = Solution.sortProductsByScores(50, 50, productStock, productSales);
        
        Assert.assertEquals(3, result.size());
        // Productos 1 y 2 tienen el mismo score: (100000*50 + 50000*50) = 7.5M
        // Producto 3 tiene score: (50000*50 + 100000*50) = 7.5M
        // Los tres tienen el mismo score, así que pueden estar en cualquier orden
        // pero todos deben estar presentes
        assertTrue(result.contains(1L));
        assertTrue(result.contains(2L));
        assertTrue(result.contains(3L));
    }
    
    @Test
    public void testDifferentWeights() {
        // Probar con diferentes ponderaciones
        List<ProductSales> productSales = new ArrayList<>();
        productSales.add(new ProductSales(1L, 100000.0));
        productSales.add(new ProductSales(2L, 50000.0));
        
        List<ProductStock> productStock = new ArrayList<>();
        productStock.add(new ProductStock(1L, 50000L));
        productStock.add(new ProductStock(2L, 100000L));
        
        // 75% stock, 25% sales
        List<Long> result = Solution.sortProductsByScores(75, 25, productStock, productSales);
        
        Assert.assertEquals(2, result.size());
        // Producto 2: 100000*75 + 50000*25 = 7.5M + 1.25M = 8.75M
        // Producto 1: 50000*75 + 100000*25 = 3.75M + 2.5M = 6.25M
        Assert.assertEquals(Long.valueOf(2L), result.get(0));
        Assert.assertEquals(Long.valueOf(1L), result.get(1));
    }

}
