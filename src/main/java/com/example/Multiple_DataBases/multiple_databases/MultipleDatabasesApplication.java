package com.example.Multiple_DataBases.multiple_databases;

import com.example.Multiple_DataBases.multiple_databases.oderRepository.OrderDao;
import com.example.Multiple_DataBases.multiple_databases.orderEntity.Orders;
import com.example.Multiple_DataBases.multiple_databases.productRepository.ProductDao;
import com.example.Multiple_DataBases.multiple_databases.product_entity.Product;
import com.example.Multiple_DataBases.multiple_databases.product_entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;


@SpringBootApplication
public class MultipleDatabasesApplication implements CommandLineRunner {
	@Autowired
	private ProductDao Productdao;

	@Autowired
	Student student;


	@Autowired
	OrderDao orderDao;
	public static void main(String[] args) {
		SpringApplication.run(MultipleDatabasesApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		Product product =new Product(6,"wifi rooter",8900.00);
		Productdao.save(product);

		Orders order=new Orders(1,"online", LocalDate.now());
		orderDao.save(order);
		System.out.println("*******// INSERTED//  ********** ");

	}
}
//end of goal is to product data is need  to be sent to my sql and the orders data sent for postgresql