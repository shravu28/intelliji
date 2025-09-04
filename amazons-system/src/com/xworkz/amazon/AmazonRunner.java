package com.xworkz.amazon;

public class AmazonRunner {



        public static void main(String[] args) {
            System.out.println("main started");

            Product product = new Product();

            product.setProductId(1);
            product.setProductName("iphone");
            Product product1 = new Product();

            product1.setProductId(2);
            product1.setProductName("macbook");
            Product product2 = new Product();

            product2.setProductId(3);
            product2.setProductName("Food beverages");
            product2.setCategory("lays");
            Product product3 = new Product();

            product3.setProductId(4);
            product3.setProductName("personal care");
            product3.setStockQuantity(1);
            product3.setCategory("nivea cream");
            Product product4 = new Product();

            product4.setProductId(5);
            product4.setProductName("fashion apparel");
            product4.setStockQuantity(1);
            Product product5 = new Product();

            product5.setProductId(6);
            product5.setProductName("chocolates");
            product5.setProductDescription("instant foods");

            Amazon amazon = new Amazon();
            amazon.addProducts(product);
            amazon.addProducts(product1);
            amazon.addProducts(product2);
            amazon.addProducts(product3);
            amazon.addProducts(product4);
            amazon.addProducts(product5);

            amazon.getAllProduct();

            System.out.println("Product id:"+product.getProductId());
            System.out.println("Product name:"+product.getBrandName());
            System.out.println("Product id:"+product1.getProductId());
            System.out.println("Product name:"+product1.getBrandName());
            System.out.println("Product id:"+product2.getProductId());
            System.out.println("Product name:"+product2.getProductName());
            System.out.println("Product id:"+product3.getProductId());
            System.out.println("Product name:"+product3.getProductName());
            System.out.println("Product id:"+product4.getProductId());
            System.out.println("Product name:"+product4.getProductName());
            System.out.println("Product id:"+product5.getCategory());
            System.out.println("Product name:"+product5.getProductDescription());

        }
    }








