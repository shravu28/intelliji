package com.xworkz.shopingmall;



public class ShoppingMallRunner {


        public static void main(String[] args) {
            System.out.println("main started");

            ShoppingMall shoppingMall = new ShoppingMall();

            shoppingMall.setShoppingMallId(1);
            shoppingMall.setShoppingMallName("OrianMall");
            ShoppingMall shoppingMall1 = new ShoppingMall();

            shoppingMall1.setShoppingMallId(2);
            shoppingMall1.setShoppingMallName("mantri mall");
            ShoppingMall shoppingMall2 = new ShoppingMall();

            shoppingMall2.setShoppingMallId(3);
            shoppingMall2.setShoppingMallName("lulu mall");
            shoppingMall2.setAddress("bengaluru");
            ShoppingMall shoppingMall3 = new ShoppingMall();

            shoppingMall3.setShoppingMallId(4);
            shoppingMall3.setShoppingMallName("city centre");
            shoppingMall3.setAddress("shivamogga");
            shoppingMall3.setBrandName("Zudio");
            ShoppingMall shoppingMall4 = new ShoppingMall();

            shoppingMall4.setShoppingMallId(5);
            shoppingMall4.setShoppingMallName("Asia mall");
            shoppingMall4.setAddress("Bengaluru");
            ShoppingMall shoppingMall5 = new ShoppingMall();

            shoppingMall5.setShoppingMallId(6);
            shoppingMall5.setShoppingMallName("vegha city");
            shoppingMall5.setBrandName("Puma");

            Shop shop = new Shop();
            shop.addShoppingMall(shoppingMall);
            shop.addShoppingMall(shoppingMall1);
            shop.addShoppingMall(shoppingMall2);
            shop.addShoppingMall(shoppingMall3);
            shop.addShoppingMall(shoppingMall4);
            shop.addShoppingMall(shoppingMall5);

            shop.getAllShoppingMall();

            System.out.println("ShoppingMall id:"+shoppingMall.getShoppingMallId());
            System.out.println("ShoppingMall name:"+shoppingMall.getShoppingMallName());
            System.out.println("ShoppingMall id:"+shoppingMall1.getShoppingMallId());
            System.out.println("ShoppingMall name:"+shoppingMall1.getShoppingMallName());
            System.out.println("ShoppingMall id:"+shoppingMall2.getShoppingMallId());
            System.out.println("ShoppingMall name:"+shoppingMall2.getShoppingMallName());
            System.out.println("ShoppingMall id:"+shoppingMall3.getShoppingMallId());
            System.out.println("ShoppingMall name:"+shoppingMall3.getShoppingMallName());
            System.out.println("ShoppingMall id:"+shoppingMall4.getShoppingMallId());
            System.out.println("ShoppingMall name:"+shoppingMall4.getShoppingMallName());
            System.out.println("ShoppingMall id:"+shoppingMall5.getShoppingMallId());
            System.out.println("ShoppingMall name:"+shoppingMall5.getShoppingMallName());

        }
    }










