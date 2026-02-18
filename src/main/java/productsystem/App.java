package productsystem;

import java.sql.Connection;
import java.sql.DriverManager;

import java.util.ArrayList;
import java.util.Scanner;



public class App {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("商品管理システム");
            System.out.println("1.ログイン　2.新規登録　3.パスワードを忘れた　4.キャンセル");
            System.out.println("番号を入力してください。");

            String choose = sc.next();
            switch (choose) {
                case "1" -> login();
                case "2" -> register();
                case "3" -> forgetPassword();
                case "4" -> {
                    System.out.println("キャンセル");
                    System.exit(0);
                }
                default -> System.out.println("機能以外の番号を入力しました。");
            }
        }

    }


    private static void login() {
        UserDao userDao = new UserDao();
        Scanner sc = new Scanner(System.in);
        for (int i = 0 ; i < 3 ; i++) {
            System.out.println("ユーザー名を入力してください。");
            String username = sc.next();

//        ユーザー名が存在するか存在しないかを確認
            boolean flag = userDao.existsUsername(username);
            if (!flag){
                System.out.println("ユーザー名が存在しない、まず新規登録してください。");
                return;
            }
            System.out.println("パスワードを入力してください。");
            String password = sc.next();

            boolean result = userDao.login(username,password);
            if (result){
                System.out.println("ログインしました！");
//                商品管理システムにアクセス
                ProductSystem productSystem = new ProductSystem();
                productSystem.startProductSystem();
                break;
            }else {
                if (i == 2){
                    System.out.println("ログインに3回失敗したため、アカウントがロックされました。");
                }else{
                    System.out.println("ログインに失敗しました。残り " + (2 - i) + " 回です。");
                }
            }
        }

    }



    private static void register() {

        Scanner sc = new Scanner(System.in);
        String username;
        String password;

        while (true) {
            System.out.println("ユーザー名を入力してください。");
             username = sc.next();


//        ユーザー名が重複しない
//        ユーザー名の長さは３〜15

            boolean flag1 = checkUsername(username);
            if (!flag1) {
                System.out.println("用户名格式不满足条件，需要重新输入");
                continue;
            }


//        ユーザー名重複しない
            UserDao userDao = new UserDao();
            boolean exists = userDao.existsUsername(username);
            if (exists) {
                System.out.println("ユーザー名が存在しています。再度入力してください。");
            } else {
                System.out.println("ユーザー名" + username + "登録しました。");
                break;
            }

        }

        //        パスワード：アルファベットと数字
        //        パスワードの長さは７〜15
        while (true) {
            System.out.println("パスワードを入力してください。");
            password = sc.next();

            if (!checkUserPassword(password)) {
                System.out.println("パスワードは英数字7〜15文字です。");
                continue;
            }

            System.out.println("もう一度パスワードを入力してください。");
            String password2 = sc.next();

            if (!password.equals(password2)) {
                System.out.println("パスワードが一致しません。再入力してください。");
                continue;
            }

            //パスワード格式OK
            break;
        }

        UserDao userDao = new UserDao();
        userDao.register(username,password);
        System.out.println("新規登録しました。");

    }

    private static boolean checkUserPassword(String password) {
        int len = password.length();
        if (len < 7 || len > 15) {
            return false;
        }
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || (c >= '0' && c <= '9'))) {
                return false;
            }
        }
        int count = 0;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (!((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z'))) {
                count++;
                break;

            }
        }
        return count > 0;
    }

    private static boolean checkUsername(String username) {
        int len = username.length();
        if (len < 3 || len > 15) {
            return false;
        }
        return true;

    }

    private static void forgetPassword() {
        Scanner sc = new Scanner(System.in);
        System.out.println("ユーザー名を入力してください");
        String username = sc.next();

        UserDao userDao = new UserDao();
        boolean exists = userDao.existsUsername(username);
        if (!exists){
            System.out.println("ユーザー名が存在しない");
            return;
        }

        String password;
        while (true) {
            System.out.println("新しいパスワードを入力してください");
            password = sc.next();
            System.out.println("もう一度パスワードを入力してください。");
            String againPassword = sc.next();
            if (password.equals(againPassword)){
                System.out.println("パスワードが一致しています。");
                break;
            }else {
                System.out.println("パスワードが不一致。再度パスワードを設定してください。");
                continue;
            }
        }


//        ユーザーを取得
        userDao.updatePassword(username,password);
        System.out.println("パスワードを変更しました。");
    }


}

