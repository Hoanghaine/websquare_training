package com.inswave.wrm.sample.service.impl;
 
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
 
import javax.annotation.Resource;
 
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
 
import com.inswave.wrm.sample.dao.TrainingDao;
import com.inswave.wrm.sample.service.TrainingService;
 
@Service("trainingService")
public class TrainingServiceImpl implements TrainingService {
 
 
    @Resource(name = "trainingDao")
    private TrainingDao trainingDao;
 
    @Override
    public List<Map> selectStores(Map param) {
        return trainingDao.selectStores(param);
    }
    @Override
    public List<Map> selectProducts(Map param) {
        return trainingDao.selectProducts(param);
    }
    @Override
    public List<Map> selectProductsBasic() {
        return trainingDao.selectProductsBasic();
    }
    @Override
    public List<Map> selectOrders(Map param) {
        return trainingDao.selectOrders(param);
    }
    @Override
    @Transactional
    public int updateOrderAndStock(Map<String, Object> param) {

        Map<String, Object> oldOrder = trainingDao.selectOrderByCode(param.get("ORDER_CODE").toString());
        if (oldOrder == null) {
            throw new RuntimeException("Order not found");
        }
 
        int oldCount = Integer.parseInt(oldOrder.get("ORDER_COUNT").toString());
        String storeCd = oldOrder.get("STORE_CD").toString();
        String prodCd = oldOrder.get("PROD_CD").toString();
        int newCount = Integer.parseInt(param.get("NEW_COUNT").toString());
 
        int diff = newCount - oldCount;
 
        if (diff > 0) { 
            Map<String, Object> stock = trainingDao.selectStoreCount(
                Map.of("STORE_CD", storeCd, "PROD_CD", prodCd)
            );
 
            int storeCount = Integer.parseInt(stock.get("STORE_COUNT").toString());
            if (storeCount < diff) {
                return -1; // 
            }
        }

        Map<String, Object> stockParam = new HashMap<>();
        stockParam.put("STORE_CD", storeCd);
        stockParam.put("PROD_CD", prodCd);
        stockParam.put("DIFF", -diff); 
        trainingDao.updateStoreStock(stockParam);
 
        return trainingDao.updateOrderCount(param);
    }
 
 
    
    @Override
    @Transactional
    public void addOrder(Map<String, Object> orderData) {
        int inserted = trainingDao.insertOrder(orderData);
        if (inserted == 0) {
            throw new RuntimeException("Failed to insert order");
        }
 
        int updated = trainingDao.decreaseStoreCount(orderData);
        if (updated == 0) {
            throw new RuntimeException("Failed to update store count");
        }
    }   
    
    @Override
    public  Map<String, Object> selectStoreCount(Map<String, Object> params)  throws Exception{
        return trainingDao.selectStoreCount(params);
    }
    @Override
    public List<Map<String, Object>> selectIncomeList(Map<String, Object> param) {
        return trainingDao.selectIncomeList(param);
    }

    @Override
    public int insertStoreHouse(Map param) {
        return trainingDao.insertStoreHouse(param);
    }
    @Override
    public int updateStoreHouseCount(Map param) {
        return trainingDao.updateStoreHouseCount(param);
    }
    @Override
    @Transactional
    public void batchUpdateStoreHouse(List<Map<String, Object>> updateList) {
        for (Map<String, Object> updateItem : updateList) {
        	trainingDao.updateStoreHouseCount(updateItem);
        }
    }
    @Override
    public int deleteStoreHouse(Map param) {
        return trainingDao.deleteStoreHouse(param);
    }
    
    @Override
    public Map<String, Object> selectOneProduct(Map<String, Object> param) {
        return trainingDao.selectOneProduct(param);
    }
 
    @Override
    public int insertProduct(Map param) {
        return trainingDao.insertProduct(param);
    }
    @Override
    public int updateProduct(Map param) {
        return trainingDao.updateProduct(param);
    }
    @Override
    @Transactional
    public void batchUpdateProduct(List<Map<String, Object>> updateList) {
        for (Map<String, Object> updateItem : updateList) {
        	trainingDao.updateProduct(updateItem);
        }
    }

    @Override
    @Transactional
    public int batchDeleteProduct(List<Map<String, Object>> deleteList) {
        int delCount = 0;
        for (Map<String, Object> deleteItem : deleteList) {
            delCount += trainingDao.deleteProduct(deleteItem);
        }
        return delCount;
    }
    
    
    @Override
    public int deleteStoreHouseBatch(List<Map<String, Object>> deleteList) {
        return trainingDao.deleteStoreHouseBatch(deleteList);
    }
    @Override
    public List<Map> searchProductByKeyword(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return trainingDao.selectProducts(null);

        Map<String, Object> param = new HashMap<>();
        param.put("keyword", keyword); 

        if (keyword.length() <= 5) {
            return trainingDao.searchProductByProdCd(param);
        } else {
            return trainingDao.searchProductByProdNm(param);
        }
    }
    @Override
    public List<Map> selectStoreHouse(Map<String, Object> param) {
        String keyword = (String) param.get("KEYWORD");
        if (keyword != null && !keyword.isEmpty()) {
            if (keyword.length() <= 5) {
                param.put("SEARCH_PROD_CD", keyword);
            } else {
                param.put("SEARCH_PROD_NM", keyword);
            }
        }
        return trainingDao.selectStoreHouse(param);
    }
    @Override
    public Map<String, Object> selectOneStoreHouse(Map param) {
        return trainingDao.selectOneStoreHouse(param);
    }
}