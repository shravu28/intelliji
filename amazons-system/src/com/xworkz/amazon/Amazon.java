package com.xworkz.amazon;

public class Amazon {



        Product[] products = new Product[6];
        int index;

        public boolean addProducts(Product product){
            boolean isProductAdded = false;
            if (product !=null){
                products[index++]=product;
                isProductAdded = true;

            }
            else{
                System.out.println("Invalid Product");
            }
            return isProductAdded;

        }
        public void getAllProduct(){
            System.out.println("List of product are:");
            for(Product product:products)
                System.out.println("The product is:"+product.getProductId());
        }
    }


