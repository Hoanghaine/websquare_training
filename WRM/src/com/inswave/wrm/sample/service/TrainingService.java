package com.inswave.wrm.sample.service;
 
import java.util.List;
import java.util.Map;
 
public interface TrainingService {
    List<Map> selectStores(Map param);
    List<Map> selectProducts(Map param);
    List<Map> selectProductsBasic();
    List<Map> selectOrders(Map param);
    int updateOrderAndStock(Map<String, Object> param);
    public void addOrder(Map<String, Object> orderData);
    Map<String, Object> selectStoreCount(Map<String, Object> params)  throws Exception;
    List<Map<String, Object>> selectIncomeList(Map<String, Object> param) ;
    int insertStoreHouse(Map param);
    Map<String, Object> selectOneStoreHouse(Map param);
    int updateStoreHouseCount(Map param);
    void batchUpdateStoreHouse(List<Map<String, Object>> updateList);
    
    int deleteStoreHouse(Map param);
    int deleteStoreHouseBatch(List<Map<String, Object>> deleteList);
    
    Map<String, Object> selectOneProduct(Map<String, Object> param);
    int insertProduct(Map<String, Object> param);
    int updateProduct(Map<String, Object> param);
    void batchUpdateProduct(List<Map<String, Object>> updateList);
    int batchDeleteProduct(List<Map<String, Object>> deleteList);
    List<Map> searchProductByKeyword(String keyword);
    List<Map> selectStoreHouse(Map<String, Object> param);
}