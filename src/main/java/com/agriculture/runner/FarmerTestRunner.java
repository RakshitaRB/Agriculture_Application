package com.agriculture.runner;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.agriculture.entity.User;
import com.agriculture.service.FarmerProfileService;

@Component
public class FarmerTestRunner implements CommandLineRunner{

	@Autowired
	private FarmerProfileService fpservice;
	
	@Override
	public void run(String... args) throws Exception {
		Scanner sc = new Scanner(System.in);
		int choice = 0;
		do {
			System.out.println("\n==================================");
            System.out.println("       FARMER DASHBOARD");
            System.out.println("==================================");

         

            System.out.println("\n1.  Create Farmer Profile");
            System.out.println("2.  Add Product");
            System.out.println("3.  View My Products");
            System.out.println("4.  Update Product");
            System.out.println("5.  Delete Product");
            System.out.println("6.  View Received Orders");
            System.out.println("7.  Update Order Status");
            System.out.println("8.  Manage Delivery");
            System.out.println("9.  View Market Prices");
            System.out.println("10. View Notifications");
            System.out.println("11. Logout");

            System.out.println("----------------------------------");
            System.out.print("Enter your choice: ");
            
			switch(choice) {
			
			}
			
		}while(choice !=7);
		
		
	}

    
}