package com.Straeminjava.Stream;

import com.Straeminjava.StreamInterface.forimpl;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");

        // Create an anonymous class implementation of forimpl
//        forimpl i = new forimpl() {
//            @Override
//            public void Saytohi() {
//                System.out.println("Say hi");
//            }
//        };
//
//        // Call the method
//        i.Saytohi();
//    }
        
        
        forimpl i = ()-> {
              System.out.println("Say hi");
        };
        
        i.Saytohi();
    }
}

