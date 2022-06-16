//package com.alan.main;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.ApplicationArguments;
//import org.springframework.boot.ApplicationRunner;
//import org.springframework.stereotype.Component;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.alan.cms.shopping.controller.ShoppingController;
//import com.alan.cms.shopping.service.ShoppingServiceImpl;
//
//@Component
//public class HelloController implements ApplicationRunner{
//	@Autowired
//	ShoppingServiceImpl shoppingService;
//	
//	@Autowired
//	ShoppingController shoppingController;
//	
//	@Override
//	public void run(ApplicationArguments args) throws Exception {
//		System.out.println(shoppingService);
//		System.out.println(shoppingController.getshoppingService());
//	}
//}