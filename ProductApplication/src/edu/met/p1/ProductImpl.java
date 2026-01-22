package edu.met.p1;

import org.springframework.context.*;
import org.springframework.context.support.*;
import java.util.*;

public class ProductImpl {

	private static ApplicationContext ctx;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ctx = new ClassPathXmlApplicationContext("AppCtx.xml");
		
		//get the dao bean
		ProductDao p1 = (ProductDao)ctx.getBean("productDao");
		List<Product> l1 = p1.getAllProducts();
		
		//Traverse through this list
		System.out.println("pid \tpname\tdesc \t\tprice ");
		System.out.println("---------------------------------------");
		for(Product p:l1)
		{
			System.out.print(p.getPid()+"\t");
			System.out.print(p.getPname()+"\t");
			System.out.print(p.getPdesc()+"\t");
			System.out.print(p.getPrice()+"\t\n");
		}
		System.out.println("---------------------------------------");
		
	}

}
