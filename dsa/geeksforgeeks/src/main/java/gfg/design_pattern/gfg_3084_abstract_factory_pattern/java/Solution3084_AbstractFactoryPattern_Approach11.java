package gfg.design_pattern.gfg_3084_abstract_factory_pattern.java;

// Problem: Abstract Factory Pattern
// Source: https://www.geeksforgeeks.org/abstract-factory-pattern/

import java.util.*;
public   class   Solution3084_AbstractFactoryPattern_Approach11   { 
      public   static   void   main ( String []   args ) 
      { 
          // Creating cars for North America 
          CarFactory   northAmericaFactory 
              =   new   NorthAmericaCarFactory (); 
          Car   northAmericaCar 
              =   northAmericaFactory . createCar (); 
          CarSpecification   northAmericaSpec 
              =   northAmericaFactory . createSpecification (); 

          northAmericaCar . assemble (); 
          northAmericaSpec . display (); 

          // Creating cars for Europe 
          CarFactory   europeFactory   =   new   EuropeCarFactory (); 
          Car   europeCar   =   europeFactory . createCar (); 
          CarSpecification   europeSpec 
              =   europeFactory . createSpecification (); 

          europeCar . assemble (); 
          europeSpec . display (); 
      } 
 }
