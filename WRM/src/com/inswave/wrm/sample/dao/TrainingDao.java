package com.inswave.wrm.sample.dao;
 
import java.util.List;
import java.util.Map;
 
import org.springframework.stereotype.Repository;
 
@Repository("trainingDao")
public interface TrainingDao {

    // Store
    List<Map> selectStores(Map param);
    Map<String, Object> selectStoreCount(Map<String, Object> param); 
    int updateStoreStock(Map<String, Object> param);                
    int decreaseStoreCount(Map<String, Object> param);
    // Product
    
    List<Map> selectProducts(Map param);
    List<Map> selectProductsBasic();
    // Order
    List<Map> selectOrders(Map param);
    int insertOrder(Map param);
    int updateOrderCount(Map<String, Object> param); 
    Map<String, Object> selectOrderByCode(String orderCode);
    //Income
    List<Map<String, Object>> selectIncomeList(Map<String, Object> param);
    
 // Store House CRUD
    int insertStoreHouse(Map param);
    int updateStoreHouseCount(Map param); 
    int deleteStoreHouse(Map param);
    int deleteStoreHouseBatch(List<Map<String, Object>> deleteList);
    Map<String, Object> selectOneStoreHouse(Map param);
    
 // Product CRUD
    int insertProduct(Map<String, Object> param);
    int updateProduct(Map<String, Object> param);
    int deleteProduct(Map<String, Object> param);
    Map<String, Object> selectOneProduct(Map<String, Object> param);
    List<Map> searchProductByProdCd(Map<String, Object> param);
    List<Map> searchProductByProdNm(Map<String, Object> param);
    List<Map> selectStoreHouse(Map<String, Object> param);
}