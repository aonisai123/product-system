package productsystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ProductDao {

//    商品登録
    public boolean addProduct(Product product) {
        String sql = "INSERT INTO product(product_id, name, price, stock) VALUES(?,?,?,?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1,product.getProductId());
            ps.setString(2,product.getName());
            ps.setInt(3,product.getPrice());
            ps.setInt(4,product.getStock());

            return ps.executeLargeUpdate() > 0;
        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

//    商品削除
    public boolean deleteProduct(String productId) {
        String sql = "DELETE FROM product WHERE product_id = ?";

        try(Connection conn = DBUtil.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1,productId);;
            int result = ps.executeUpdate();
            return result > 0;

        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

//    商品検索
    public Product findById(String productId){
        String sql = "SELECT * FROM product WHERE product_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1,productId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                Product product = new Product();
                product.setProductId(rs.getString("product_id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getInt("price"));
                product.setStock(rs.getInt("stock"));

                return product;
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

//    商品一覧
    public ArrayList<Product> findALL(){

        ArrayList<Product> list = new ArrayList<>();

        String sql = "SELECT * FROM product ORDER BY product_id";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){

            while (rs.next()){

                Product product = new Product();
                product.setProductId(rs.getString("product_id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getInt("price"));
                product.setStock(rs.getInt("stock"));

                list.add(product);
            }
        }catch (Exception e){
            e.printStackTrace();
        }
        return list;
    }

//    商品編集
    public boolean updateProduct(Product product){
        String sql = "UPDATE product SET name = ?, price = ?, stock = ? WHERE product_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setString(1, product.getName());
            ps.setInt(2, product.getPrice());
            ps.setInt(3,product.getStock());
            ps.setString(4,product.getProductId());

            int result = ps.executeUpdate();
            return result > 0;

        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }

//    在庫更新
    public boolean updateStock(String productId,int newStock){
        String sql = "UPDATE product SET stock = ? WHERE product_id = ?";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){

            ps.setInt(1,newStock);
            ps.setString(2,productId);

            int result = ps.executeUpdate();
            return  result > 0;

        }catch (Exception e){
            e.printStackTrace();
            return false;
        }
    }
}
