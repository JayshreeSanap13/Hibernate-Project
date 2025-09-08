package com.example.Laptop;

import com.example.Laptop.DAO.laptopDAOInterface;
import com.example.Laptop.DAO.laptopImpl;
import com.example.Laptop.Entity.laptop;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Scanner;

@SpringBootApplication
public class LaptopApplication {

	public static void main(String[] args) {
		SpringApplication.run(LaptopApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(laptopImpl theLaptop){
		return runner ->
		{
			Scanner sc = new Scanner(System.in);
			//Add laptop
//			for(int i=0;i<5;i++){
				System.out.println("Enter the IMEI Number: ");
				int imei_num=sc.nextInt();
				sc.nextLine();
				System.out.println("Enter model: ");

				String model=sc.nextLine();
				System.out.println("Enter brand: ");
				String brand=sc.nextLine();
				//sc.next();
				System.out.println("Enter processor: ");
				String processor=sc.nextLine();
				//sc.next();

				theLaptop.addLaptop(new laptop(imei_num,model,brand,processor));
				System.out.println("laptop saved!");
//			}
//
			// Fetch laptop by id
//			System.out.print("Enter the id : ");
//			int id=sc.nextInt();
//
//			laptop foundLaptop = theLaptop.findById(id);
//			if(foundLaptop!=null){
//				System.out.println("Laptop found: "+foundLaptop);
//			}else{
//				System.out.println("Laptop not fount!");
//			}

			//fetch by imei number
//			System.out.print("Enter the imei_num: ");
//			int imei_num=sc.nextInt();
//
//			laptop foundLap = theLaptop.findByImeiNum(imei_num);
//			if(foundLap!=null){
//				System.out.println("Laptop found: "+foundLap);
//			}else{
//				System.out.println("Laptop not found!");
//			}

//             // remove laptop by id
//			System.out.print("Enter the ID: ");
//			int id=sc.nextInt();
//			theLaptop.removeById(id);

			//update by id
//			System.out.print("Enter the ID: ");
//			int id=sc.nextInt();
//			theLaptop.update(id);




		};

	}
}
