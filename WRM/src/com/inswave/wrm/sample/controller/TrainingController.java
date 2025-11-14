package com.inswave.wrm.sample.controller;
 
import java.util.HashMap;
import java.util.List;
import java.util.Map;
 
import javax.annotation.Resource;
 
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
 
import com.inswave.wrm.sample.service.TrainingService;
import com.inswave.wrm.util.Result;
 
@Controller
public class TrainingController {
 
	@Resource(name = "trainingService")
	private TrainingService trainingService;
 
	// Store 조회
    @RequestMapping(value="/training/stores", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> selectStores() {
        Result result = new Result();
        try {
            result.setData("dlt_stores", trainingService.selectStores(null));
            result.setStatusMsg(result.STATUS_SUCESS, "Store 조회가 완료되었습니다.");
        } catch (Exception ex) {
            ex.printStackTrace();
            result.setMsg(result.STATUS_ERROR, "Store 조회 중 오류가 발생했습니다.");
        }
        return result.getResult();
    }
    @RequestMapping(value = "/training/orders/search", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> selectOrders(@RequestBody Map<String, Object> param) {
        Result result = new Result();
        try {
            Map searchParam = (Map) param.getOrDefault("dma_orderSearch", new HashMap<>());
 
            result.setData("dlt_orders", trainingService.selectOrders(searchParam));
            result.setStatusMsg(result.STATUS_SUCESS, "Order 조회가 완료되었습니다.");
        } catch (Exception ex) {
            ex.printStackTrace();
            result.setMsg(result.STATUS_ERROR, "Order 조회 중 오류가 발생했습니다.");
        }
        return result.getResult();
    }
    @RequestMapping(value = "/training/orders", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> insertOrders(@RequestBody Map<String, Object> param) {
        Result result = new Result();
        try {
            Map<String, Object> newOrder = (Map<String, Object>) param.getOrDefault("dma_newOrder", new HashMap<>());
            trainingService.addOrder(newOrder);
 
            result.setStatusMsg(result.STATUS_SUCESS, "Order 등록이 완료되었습니다.");
 
        } catch (Exception ex) {
            ex.printStackTrace();
            result.setMsg(result.STATUS_ERROR, "Order 등록 중 오류가 발생했습니다.");
        }
        return result.getResult();
    }
    @RequestMapping(value = "/training/order-count", method = RequestMethod.PUT)
    public @ResponseBody Map<String, Object> updateOrderCount(@RequestBody Map<String, Object> param) {
        Result result = new Result();
        try {
            Map<String, Object> updateParam =
                (Map<String, Object>) param.getOrDefault("dma_updateOrderCount", new HashMap<>());
 
            int updated = trainingService.updateOrderAndStock(updateParam);
 
            if (updated == -1) {
                result.setStatusMsg(result.STATUS_WARNING, "재고가 부족합니다.");
            } else if (updated > 0) {
                result.setStatusMsg(result.STATUS_SUCESS, "Order 수량이 수정되었습니다.");
            } else {
                result.setStatusMsg(result.STATUS_WARNING, "변경할 Order가 없습니다.");
            }
 
        } catch (Exception ex) {
            ex.printStackTrace();
            result.setMsg(result.STATUS_ERROR, "Order 수정 중 오류가 발생했습니다.");
        }
        return result.getResult();
    }
 
 
// Product 조회
    @RequestMapping(value = "/training/products", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> selectProducts(@RequestBody Map<String, Object> param) {
        Result result = new Result();
        try {
            Map<String, Object> dmaProductSearch = (Map<String, Object>) param.getOrDefault("dma_productSearch", new HashMap<>());
 
            result.setData("dlt_products", trainingService.selectProducts(dmaProductSearch));
            result.setStatusMsg(result.STATUS_SUCESS, "Product 조회가 완료되었습니다.");
        } catch (Exception ex) {
            ex.printStackTrace();
            result.setMsg(result.STATUS_ERROR, "Product 조회 중 오류가 발생했습니다.");
        }
        return result.getResult();
    }
    
    @RequestMapping(value = "/training/product-basic", method = RequestMethod.GET)
    public @ResponseBody Map<String, Object> selectProductsBasic() {
        Result result = new Result();
        try {

            result.setData("dlt_product_basic", trainingService.selectProductsBasic());
            result.setStatusMsg(result.STATUS_SUCESS, "Product 조회가 완료되었습니다.");
        } catch (Exception ex) {
            ex.printStackTrace();
            result.setMsg(result.STATUS_ERROR, "Product 조회 중 오류가 발생했습니다.");
        }
        return result.getResult();
    }
    @RequestMapping( value="/training/store-count" , method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> getStoreCount(@RequestBody Map<String, Object> param){
        Result result = new Result();
        try {
            Map searchParam = (Map) param.getOrDefault("dma_getStoreCount", new HashMap<>());
 
            Map<String, Object> storeCountData =  trainingService.selectStoreCount(searchParam);
            result.setData("dma_storeCount",storeCountData);
            result.setStatusMsg(result.STATUS_SUCESS, "Store count retrieved successfully");
        } catch (Exception ex) {
            ex.printStackTrace();
            result.setMsg(result.STATUS_ERROR, "Error retrieving store count");
        }
        return result.getResult();
    }
    @RequestMapping(value = "/training/income-list", method = RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> getIncomeList(@RequestBody Map<String, Object> param) {
        Result result = new Result();
        try {
            Map<String, Object> searchParam = (Map<String, Object>) param.getOrDefault("dma_searchIncome", new HashMap<>());
 
            String storeCd = (String) searchParam.get("storeCd");
            String startDate = (String) searchParam.get("startDate");
            String endDate = (String) searchParam.get("endDate");
 
            if ((storeCd == null || storeCd.isEmpty()) &&
                (startDate == null || startDate.isEmpty()) &&
                (endDate == null || endDate.isEmpty())) {
 
                result.setData("dlt_incomeList", "");
                result.setStatusMsg(Result.STATUS_SUCESS, "Income list retrieved successfully");
                return result.getResult();
            }
 
            List<Map<String, Object>> incomeList = trainingService.selectIncomeList(searchParam);
            result.setData("dlt_incomeList", incomeList);
            result.setStatusMsg(Result.STATUS_SUCESS, "Income list retrieved successfully");
 
        } catch (Exception ex) {
            ex.printStackTrace();
            result.setMsg(Result.STATUS_ERROR, "Error retrieving income list");
        }
        return result.getResult();
    }
    
 // Store House CRUD
    @RequestMapping(value="/training/store-house/search", method=RequestMethod.POST)
    public @ResponseBody Map<String, Object> getStoreHouse(@RequestBody Map<String, Object> param) {
        Result result = new Result();
        Map<String, Object> searchParam = (Map<String, Object>) param.getOrDefault("dma_storeHouse", new HashMap<>());
        result.setData("dlt_storeHouse", trainingService.selectStoreHouse(searchParam));
        result.setStatusMsg(result.STATUS_SUCESS, "조회 완료");
        return result.getResult();
    }
    @RequestMapping(value="/training/store-house", method=RequestMethod.PUT)
    public @ResponseBody Map<String, Object> updateStoreHouseCount(@RequestBody Map<String, Object> param) {
        Result result = new Result();
        trainingService.updateStoreHouseCount(param);
        result.setStatusMsg(result.STATUS_SUCESS, "수정 완료");
        return result.getResult();
    }
    @RequestMapping(value="/training/store-house", method=RequestMethod.POST)
    public @ResponseBody Map<String, Object> insertStoreHouse(@RequestBody Map<String, Object> param) {
        Result result = new Result();
        Map<String, Object> dmaAddStoreHouse = (Map<String, Object>) param.getOrDefault("dma_addStoreHouse", new HashMap<>());
        System.out.println(dmaAddStoreHouse);
        Map<String, Object> existingRecord = trainingService.selectOneStoreHouse(dmaAddStoreHouse); 

        if (existingRecord != null) {
            int existingCount = Integer.parseInt(existingRecord.get("store_count").toString());
            int addCount = Integer.parseInt(dmaAddStoreHouse.get("STORE_COUNT").toString());
            dmaAddStoreHouse.put("STORE_COUNT", existingCount + addCount);

            trainingService.updateStoreHouseCount(dmaAddStoreHouse);
            result.setStatusMsg(result.STATUS_SUCESS, "수량이 성공적으로 수정되었습니다.");
        } else {
            trainingService.insertStoreHouse(dmaAddStoreHouse);
            result.setStatusMsg(result.STATUS_SUCESS, "창고에 성공적으로 추가되었습니다."); 
        }

        return result.getResult();
    }
    @RequestMapping(value="/training/store-house/batch-update", method=RequestMethod.PUT)
    public @ResponseBody Map<String, Object> batchUpdateStoreHouse(@RequestBody Map<String, Object> param) {
        Result result = new Result();
        Map<String, Object> dmaUpdateList = (Map<String, Object>) param.getOrDefault("dma_updateList", new HashMap<>());
        List<Map<String, Object>> updateList = (List<Map<String, Object>>) dmaUpdateList.get("updateList");

        if (updateList == null || updateList.isEmpty()) {
            result.setStatusMsg(result.STATUS_ERROR, "업데이트할 데이터가 없습니다.");
            return result.getResult();
        }
        try {
            trainingService.batchUpdateStoreHouse(updateList);
            result.setStatusMsg(result.STATUS_SUCESS, "수정이 완료되었습니다.");
        } catch (Exception ex) {
            ex.printStackTrace();
            result.setStatusMsg(result.STATUS_ERROR, "업데이트 중 오류가 발생하였습니다. 전체 작업이 취소되었습니다.");
        }
        return result.getResult();
    }
    @RequestMapping(value="/training/store-house/batch-delete", method=RequestMethod.DELETE)
    public @ResponseBody Map<String, Object> deleteStoreHouse(@RequestBody Map<String, Object> param) {
        Result result = new Result();

        Object dmaObj = param.get("dma_deleteList");
        List<Map<String, Object>> deleteList = null;
        if (dmaObj instanceof Map) {
            Object obj = ((Map) dmaObj).get("deleteList");
            if (obj instanceof List) {
                deleteList = (List<Map<String, Object>>) obj;
            }
        }

        if (deleteList == null || deleteList.isEmpty()) {
            result.setStatusMsg(result.STATUS_ERROR, "삭제할 데이터가 없습니다.");
            return result.getResult();
        }

        int delCount = trainingService.deleteStoreHouseBatch(deleteList);
        if (delCount == deleteList.size()) {
            result.setStatusMsg(result.STATUS_SUCESS, "삭제 완료");
        } else {
            result.setStatusMsg(result.STATUS_ERROR, "일부 삭제 실패");
        }
        return result.getResult();
    }
    // Product CRUD

    @RequestMapping(value = "/training/product/search", method = RequestMethod.POST)
    public @ResponseBody Map<String, Object> productSearch(@RequestBody Map<String, Object> param) {
        Result result = new Result();
        Map<String, Object> searchParam = (Map<String, Object>) param.getOrDefault("dma_product", new HashMap<>());
        String keyword = (String) searchParam.get("KEYWORD"); 

        List<Map> products = trainingService.searchProductByKeyword(keyword);
        result.setData("dlt_product", products);
        result.setStatusMsg(result.STATUS_SUCESS, "Product 조회가 완료되었습니다.");
        return result.getResult();
    }
    
    @RequestMapping(value="/training/product", method=RequestMethod.POST)
    public @ResponseBody Map<String, Object> insertProduct(@RequestBody Map<String, Object> param) {
        Result result = new Result();
        Map<String, Object> dmaAddProduct = (Map<String, Object>) param.getOrDefault("dma_addProduct", new HashMap<>());
        System.out.println(dmaAddProduct);
        Map<String, Object> existingRecord = trainingService.selectOneProduct(dmaAddProduct); 

        if (existingRecord != null) {
            result.setStatusMsg(result.STATUS_ERROR, "이미 존재하는 상품입니다.");
        } else {
        	trainingService.insertProduct(dmaAddProduct);
            result.setStatusMsg(result.STATUS_SUCESS, "상품이 성공적으로 추가되었습니다.");
        }

        return result.getResult();
    }

    @RequestMapping(value="/training/product/batch-update", method=RequestMethod.PUT)
    public @ResponseBody Map<String, Object> batchUpdateProduct(@RequestBody Map<String, Object> param) {
        Result result = new Result();
        Map<String, Object> dmaUpdateList = (Map<String, Object>) param.getOrDefault("dma_updateList", new HashMap<>());
        List<Map<String, Object>> updateList = (List<Map<String, Object>>) dmaUpdateList.get("updateList");

        if (updateList == null || updateList.isEmpty()) {
            result.setStatusMsg(result.STATUS_ERROR, "업데이트할 데이터가 없습니다.");
            return result.getResult();
        }
        try {
        	trainingService.batchUpdateProduct(updateList);
            result.setStatusMsg(result.STATUS_SUCESS, "수정이 완료되었습니다.");
        } catch (Exception ex) {
            ex.printStackTrace();
            result.setStatusMsg(result.STATUS_ERROR, "업데이트 중 오류가 발생하였습니다. 전체 작업이 취소되었습니다.");
        }
        return result.getResult();
    }

    @RequestMapping(value="/training/product/batch-delete", method=RequestMethod.DELETE)
    public @ResponseBody Map<String, Object> batchDeleteProduct(@RequestBody Map<String, Object> param) {
        Result result = new Result();

        Object dmaObj = param.get("dma_deleteList");
        List<Map<String, Object>> deleteList = null;
        if (dmaObj instanceof Map) {
            Object obj = ((Map) dmaObj).get("deleteList");
            if (obj instanceof List) {
                deleteList = (List<Map<String, Object>>) obj;
            }
        }

        if (deleteList == null || deleteList.isEmpty()) {
            result.setStatusMsg(result.STATUS_ERROR, "삭제할 데이터가 없습니다.");
            return result.getResult();
        }

        int delCount = trainingService.batchDeleteProduct(deleteList);
        if (delCount == deleteList.size()) {
            result.setStatusMsg(result.STATUS_SUCESS, "삭제 완료");
        } else {
            result.setStatusMsg(result.STATUS_ERROR, "일부 삭제 실패");
        }
        return result.getResult();
    }

}