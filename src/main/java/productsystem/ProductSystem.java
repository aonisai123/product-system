package productsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class ProductSystem {
    public static void startProductSystem() {
        //ArrayList<Product> list = new ArrayList<>();
        ProductDao productDao = new ProductDao();
         while (true) {
            System.out.println("----------------商品管理システム----------------");
            System.out.println("1:商品登録");
            System.out.println("2:商品削除");
            System.out.println("3:商品編集");
            System.out.println("4:商品検索");
            System.out.println("5:商品一覧");
            System.out.println("6:入出庫");
            System.out.println("7:ログアウト");
            System.out.println("番号を入力してください。");

            Scanner sc = new Scanner(System.in);
            String choose = sc.next();

            switch (choose){
                case "1" -> addProduct(productDao);
                case "2" -> deleteProduct(productDao);
                case "3" -> updateProduct(productDao);
                case "4" -> queryProduct(productDao);
                case "5" -> showAllProducts(productDao);
                case "6" -> updateStock(productDao);
                case "7" ->{
                    System.out.println("ログアウト");
                    System.exit(0);
                }
                default -> System.out.println("機能以外の番号を入力しました。");
            }
        }

    }


//    商品登録
    public static void addProduct(ProductDao productDao){

        Product product = new Product();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("商品IDを入力してください。");
            String productID = sc.next();

            boolean flag = contains(productDao, productID);
            if (flag){
                System.out.println("商品IDが重複のため、再度入力してください。");
            }else {
                product.setProductId(productID);
                break;

            }
        }


        System.out.println("商品名を入力してください。");
        String name = sc.next();
        product.setName(name);

        System.out.println("商品の単価を入力してください。");
        int price = sc.nextInt();
        product.setPrice(price);

        System.out.println("商品の在庫数を入力してください。");
        int stock = sc.nextInt();
        product.setStock(stock);

        productDao.addProduct(product);

        System.out.println("商品を登録しました。");

    }

//    商品削除
    public static void deleteProduct(ProductDao productDao){
        Scanner sc = new Scanner(System.in);
        System.out.println("削除の商品IDを入力してください。");
        String productId = sc.next();

        boolean result = productDao.deleteProduct(productId);
        if (result){
            System.out.println("商品ID（" + productId + "）の商品が削除しました。");
        }else {
            System.out.println("商品IDが存在しない、削除できません。");
        }

        //int index = getIndex(list, productId);
//        index >= 0:商品ID存在
//        index = -1:商品ID存在しない、メニューに戻る
        /*if (index >= 0){
            list.remove(index);
            System.out.println("商品ID（" + productId + "）の商品が削除しました。");
        }else {
            System.out.println("商品IDが存在しない、削除できません。");
        }*/
    }

//    商品編集
    public static void updateProduct(ProductDao productDao){
        Scanner sc = new Scanner(System.in);
        System.out.println("編集の商品IDを入力してください。");
        String productId = sc.next();

        Product product = productDao.findById(productId);
        if (product == null){
            System.out.println("商品IDが存在しない。");
            return;
        }

        /*int index = getIndex(list, productId);
        if (index == -1){
            System.out.println("商品IDが存在しない。");
            return;
        }

        Product product = list.get(index);*/

        //編集
        System.out.println("商品名を編集してください。");
        String newName = sc.next();
        product.setName(newName);

        System.out.println("商品の単価を編集してください。");
        int newPrice = sc.nextInt();
        product.setPrice(newPrice);

        System.out.println("商品の在庫数を編集してください。");
        int newStock = sc.nextInt();
        product.setStock(newStock);

        productDao.updateProduct(product);

        System.out.println("商品情報を変更しました。");


    }

//    商品検索
    public static void queryProduct(ProductDao productDao){
        Scanner sc = new Scanner(System.in);
        System.out.println("検索の商品IDを入力してください。");
        String productId = sc.next();

        Product product = productDao.findById(productId);

        if (product == null){
            System.out.println("検索結果がありません");
        }else {
            System.out.println("商品ID\t商品名\t単価\t在庫数");
            System.out.println(product.getProductId() + "\t"
                    + product.getName() + "\t"
                    + product.getPrice() + "\t"
                    + product.getStock());
        }

        //int index = getIndex(list, productId);
//        index >= 0:商品ID存在
//        index = -1:商品ID存在しない、メニューに戻る
        /*if (index >= 0){
            Product product = list.get(index);
            System.out.println("商品ID\t商品名\t単価\t在庫数");
            System.out.println(product.getProductId() + "\t" + product.getName() + "\t" + product.getPrice() + "\t" + product.getStock());
        }else {
            System.out.println("検索結果がありません");
        }*/
    }

//    商品一覧
    public static void showAllProducts(ProductDao productDao){
        System.out.println("商品一覧");

        ArrayList<Product> list = productDao.findALL();


        if (list.size() == 0){
            System.out.println("商品情報がありません。まず商品を登録してください。");
            return;
        }

        System.out.println("商品ID\t商品名\t単価\t在庫数");
        for (int i = 0; i < list.size(); i++) {
            Product product = list.get(i);
            System.out.println(product.getProductId() + "\t" + product.getName() + "\t" + product.getPrice() + "\t" + product.getStock());
        }
    }

//    入出庫
    public static void updateStock(ProductDao productDao){
        Scanner sc = new Scanner(System.in);

        System.out.println("入出庫");
        System.out.println("商品IDを入力してください。");
        String productId = sc.next();

        Product product = productDao.findById(productId);
        if (product == null){
            System.out.println("商品IDが存在しない。");
            return;
        }

        /*int index = getIndex(list, productId);
        if (index == -1){
            System.out.println("商品IDが存在しない。");
            return;
        }

        Product product = list.get(index);*/

        System.out.println("1: 入庫");
        System.out.println("2: 出庫");
        System.out.println("番号を入力してください。");
        String choice = sc.next();

        System.out.println("数量を入力してください。");
        int amount = sc.nextInt();

        if (amount <= 0){
            System.out.println("数量は正の数を入力してください。");
            return;
        }

        if ("1".equals(choice)){
            // 入庫
            product.setStock(product.getStock() + amount);
            productDao.updateStock(productId,product.getStock());
            System.out.println("入庫しました。現在の在庫数：" + product.getStock());
        }else if ("2".equals(choice)){
            // 出庫
            if (product.getStock() < amount){
                productDao.updateStock(productId,product.getStock());
                System.out.println("在庫不足です。現在の在庫数：" + product.getStock());
                return;
            }
            product.setStock(product.getStock() - amount);
            productDao.updateStock(productId,product.getStock());
            System.out.println("出庫しました。現在の在庫数：" + product.getStock());
        }else {
            System.out.println("不正な番号です。");
        }
    }

//    商品ID重複しないか確認
    public static boolean contains(ProductDao productDao,String productID){
        Product product = productDao.findById(productID);
        return product != null;
    }

/*=============以下はList版のロジック（DB化の為現在未使用）================

//    商品ID重複しないか確認
    public static boolean contains(ArrayList<Product> list,String productID){
        return getIndex(list, productID) >= 0;
    }

//    商品ID検索
    public static int getIndex(ArrayList<Product> list,String productId){
        for (int i = 0; i < list.size(); i++) {
            Product product = list.get(i);
            String id = product.getProductId();

            if (id.equals(productId)){
                return i;
            }
        }
        return -1;
    }*/
}
