package es.merlinsoftware;

import es.merlinsoftware.pojo.ProductSales;
import es.merlinsoftware.pojo.ProductStock;

import java.util.*;

public class Solution {


    /*
     * Nota:
     * Como en el enunciado no se especifica qué hacer  con los productos sin información de stock o ventas,
     * se incluyen igualmente en la lista de resultados, considerando un valor de cero en los campos faltantes para el cálculo del score.
     *
     *  De ser necesario, se podría incorporar lógica adicional para excluir aquellos productos que
     *  no dispongan de stock o ventas, según los requisitos específicos del negocio.
     */


    public static List<Long> sortProductsByScores(int stockWeight, int salesWeight,
                                                  List<ProductStock> productsStockInformation,
                                                  List<ProductSales> productsSalesInformation) {

        // Crear mapas para acceso rápido por productId
        Map<Long, Long> stockMap = new HashMap<>();
        for (ProductStock ps : productsStockInformation) {
            stockMap.put(ps.getProductId(), ps.getAvailableStock());
        }

        Map<Long, Double> salesMap = new HashMap<>();
        for (ProductSales ps : productsSalesInformation) {
            salesMap.put(ps.getProductId(), ps.getSalesAmount());
        }


        // Unir todos los productIds de ambas listas para asegurar que todos los productos estén incluidos en el resultado
        // incluso si no tienen stock o ventas
        Set<Long> allProductIds = new HashSet<>();
        allProductIds.addAll(stockMap.keySet());
        allProductIds.addAll(salesMap.keySet());


        // Calcular el score ponderado para cada producto de ambas listas
        Map<Long, Double> scores = new HashMap<>();
        for (Long productId : allProductIds) {
            long stock = stockMap.getOrDefault(productId, 0L);
            double sales = salesMap.getOrDefault(productId, 0.0);
            double score = (stock * stockWeight) + (sales * salesWeight);
            scores.put(productId, score);
        }


        // Ordenar productIds por score descendente (usa TimSort vía Collections.sort)
        List<Long> result = new ArrayList<>(scores.keySet());
        result.sort((a, b) -> Double.compare(scores.get(b), scores.get(a)));
        return result;
    }

}
