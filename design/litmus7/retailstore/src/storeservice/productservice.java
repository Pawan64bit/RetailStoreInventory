package storeservice;

import java.util.List;
import storedao.productdao;
import storedto.Product;
import storedto.Electronics;
import storedto.Clothing;


public class productservice {
    productdao dao = new productdao();

    public void addProduct(Product product) throws Exception {
        try{
            //Validate product details
        } catch (Exception e) {
            //throw exception if invalid
        }

        dao.addProduct(product);
    }

    public List<Product> getAllProducts() throws Exception {
        return dao.getAllProducts();
    }

    public List<Product> getProductsByCategory(String category) throws Exception {
        return dao.getProductsByCategory(category);
    }

    public List<Product> sortProductsByPriceAsc(List<Product> products) throws Exception {
        //Uses comparator logic for sorting
        return products;
    }

    public List<Product> sortProductsByPriceDesc(List<Product> products) throws Exception {
        //Uses comparator logic for sorting
        return products;
    }

    public List<Product> sortProductsByName(List<Product> products) throws Exception {
        //Uses comparator logic for sorting
        return products;
    }
}
