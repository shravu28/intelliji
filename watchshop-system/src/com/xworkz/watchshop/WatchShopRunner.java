package com.xworkz.watchshop;

public class WatchShopRunner {


        public static void main(String[] args) {
            System.out.println("main started");

            WatchShop watchShop = new WatchShop();

            watchShop.setWatchShopId(1);
            watchShop.setWatchShopName("timeless");
            WatchShop watchShop1 = new WatchShop();

            watchShop1.setWatchShopId(2);
            watchShop1.setWatchShopName("modern and trendy");
            WatchShop watchShop2 = new WatchShop();

            watchShop2.setWatchShopId(3);
            watchShop1.setWatchShopName("tick tock trends");
            watchShop1.setAddress("bengaluru");
            WatchShop watchShop3 = new WatchShop();

            watchShop3.setWatchShopId(4);
            watchShop3.setWatchShopName("luxury");
            watchShop3.setStockQuantity(1);
            watchShop3.setBrandName("rolex");
            WatchShop watchShop4 = new WatchShop();

            watchShop4.setWatchShopId(5);
            watchShop4.setWatchShopName("watchmart");
            watchShop4.setStockQuantity(1);
            WatchShop watchShop5 = new WatchShop();

            watchShop5.setWatchShopId(6);
            watchShop5.setBrandName("titan");
            watchShop5.setWatchShopName("TimeXpress");

            Watch watch = new Watch();
            watch.addWatchShop(watchShop);
            watch.addWatchShop(watchShop1);
            watch.addWatchShop(watchShop2);
            watch.addWatchShop(watchShop3);
            watch.addWatchShop(watchShop4);
            watch.addWatchShop(watchShop5);

            watch.getAllWatchShop();

            System.out.println("Watch id:"+watchShop.getWatchShopId());
            System.out.println("Watch name:"+watchShop1.getWatchShopName());
            System.out.println("Watch id:"+watchShop1.getWatchShopId());
            System.out.println("Watch name:"+watchShop2.getBrandName());
            System.out.println("Watch id:"+watchShop2.getWatchShopId());
            System.out.println("Watch name:"+watchShop3.getWatchShopName());
            System.out.println("Watch id:"+watchShop3.getWatchShopId());
            System.out.println("Watch name:"+watchShop4.getWatchShopName());
            System.out.println("Watch id:"+watchShop4.getWatchShopId());
            System.out.println("Watch name:"+watchShop5.getWatchShopName());
            System.out.println("Watch id:"+watchShop5.getBrandName()
            );


        }
    }










