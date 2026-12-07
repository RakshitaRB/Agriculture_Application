package com.agriculture.runner;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.agriculture.enums.UserRole;
import com.agriculture.request.UserRolecreationRequest;
import com.agriculture.service.UserService;
import com.agriculture.request.LoginRequest;

@Component
public class TestRunner implements CommandLineRunner {

	@Autowired
	private UserService uservice;

	@Override
	public void run(String... args) throws Exception {
		Scanner sc = new Scanner(System.in);

		int choice = 0;
		do {
			System.out.println("WELCOME TO AGRICULTURE_APP");
			System.out.println("1.USER REGISTRATION ");
			System.out.println("2.USER LOGIN ");
			System.out.println("3.LOGOUT");
			System.out.println("----------------------------------------");
			System.out.println("Enter your choice");
			choice = sc.nextInt();

			switch (choice) {
			case 1: {
				String userrole = sc.nextLine();
				UserRolecreationRequest urcRequest = new UserRolecreationRequest();
				urcRequest.setRolename(UserRole.valueOf(userrole.toUpperCase()));
				uservice.createRole(urcRequest);
				break;
			}
			case 2: {
				LoginRequest loginRequest = new LoginRequest();

				System.out.print("Enter email: ");
				loginRequest.setEmail(sc.next());

				System.out.print("Enter password: ");
				loginRequest.setPassword(sc.next());

				try {
					uservice.ulogin(loginRequest);
					System.out.println("Login successful!");
				} catch (RuntimeException e) {
					System.out.println(e.getMessage());
				}

				break;

			}
			case 3: {
				System.out.println("Thank you for using AGRICULTURE_APP!");
				break;
			}

			default:
				System.out.println("Invalid choice!");

			}
		} while (choice != 3);
		// USER LOGIN
	    private void userLogin(Scanner sc) {

	        LoginRequest loginRequest = new LoginRequest();

	        System.out.print("Enter Email: ");
	        loginRequest.setEmail(sc.nextLine());

	        System.out.print("Enter Password: ");
	        loginRequest.setPassword(sc.nextLine());

	        try {

	            User user = uservice.ulogin(loginRequest);

	            System.out.println("\nLogin Successful!");
	            System.out.println("Welcome " + user.getFullName());

	            // ROLE-BASED DASHBOARD NAVIGATION
	            switch (user.getRole()) {

	                case FARMER:
	                    farmerTestRunner.showFarmerDashboard(user, sc);
	                    break;

	                case BUYER:
	                    buyerTestRunner.showBuyerDashboard(user, sc);
	                    break;

	                case ADMIN:
	                    adminTestRunner.showAdminDashboard(user, sc);
	                    break;

	                default:
	                    System.out.println("Invalid User Role!");
	            }

	        } catch (RuntimeException e) {

	            System.out.println("Login Failed: " + e.getMessage());
	        }
	  
	}
}
