package com.product.controller;


import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.supercsv.io.CsvBeanWriter;
import org.supercsv.io.ICsvBeanWriter;
import org.supercsv.prefs.CsvPreference;

import com.product.model.Product;
import com.product.model.ProductResponse;
import com.product.model.UserBean;
import com.product.service.ProductService;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("api/productlist/v1")
public class ProductController {
	
	@Autowired
	ProductService productService;
	
	@GetMapping("/getlist")
	public List<Product> getlist() {
		System.out.println(" getAllProduct called");

		return productService.getProductList();
	}
	

	@PostMapping("/createproduct")
	public Map<String, String> createProduct(@RequestBody List<Product> productRequest) {	
		System.out.println(">>>>>productRequest--->>>>" + productRequest);
		HashMap<String, String> map = new HashMap<>();
		boolean validation = false;
		for (int i = 0; i < productRequest.size(); i++) {
			Product p = productRequest.get(i);
			System.out.println(">>>>>prgetProductDesc " + p.getProductDesc());
			System.out.println(">>getProductId>>>" + p.getProductId());
			System.out.println(">>>getProductPrice>>" + p.getProductPrice());
			if(p.getProductName().isEmpty()) {
				 validation = true;
				map.put("response", "Product Name should not be empty ");
			}
			// @NotBlank(message = "Username is mandatory")
			//    @Size(min = 3, max = 20, message = "Username must be between 3 and 20 characters")
			
		//	p.setProductId("4444");
/// Validation logic Start 
			
			/// Validation logic End 

		}
		if (validation == false) {
			boolean res = productService.createProducts(productRequest);
			if (res) {
				map.put("response", "Successfully product created");
			} else {
				map.put("response", "Products not created");
			}
		}
		return map;
	}
	
	@PostMapping("/deleteproduct")
	public ProductResponse deleteproduct(@RequestBody List<Product> productRequest) {
		System.out.println("Start 2>>>>>In newlistController::deleteproduct()>>>>>>>>>>>>");
		System.out.println("Before Size of product List" + productService.getProductsCount());
		ProductResponse response = new ProductResponse();
		
		boolean res = productService.deleteProducts(productRequest);
		
		if(res) {
			response.setStatusCode("200");
			response.setStatusMessage("Successfully Deleted");
		} else {
			response.setStatusCode("401");
			response.setStatusMessage("Not Deleted");
		}
		return response;
	}
	
	@PostMapping("/login")
	public UserBean login(@RequestBody UserBean userBean) {
		System.out.println("Start 2 In HelloWorldController::login()>>>>>>>>>>>>");
		
		if ((userBean.getUserName().equals("abc") && userBean.getUserPassword().equals("abc"))) {
			System.out.println("User is login succesful ");
			userBean.setErrorCode("200");
			// navigate to welcome screen where it shows product page with links or tabs
			return userBean;
		} else {
			System.out.println("User is login faild due to invalid credientials ");
			userBean.setErrorCode("400");
			// show same login page
			return userBean;
		}
	}

	// single product
//	@PostMapping("/pro/{id}")
//	public product getlist(@pathVariable("id")int id) {
//		return productList.getListById(id);
//	}
//	
//	
//	@PostMapping("/pro/{proid}")
//	public List deleteproduct(@pathvariable("proid") int proId)
//	{
//		this.productList.deleteproduct(proId);
//	}
	
	 
	@GetMapping("/download/csv")
	public void exportToCSV(HttpServletResponse response) throws IOException {
		response.setContentType("text/csv");
		DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
		String currentDateTime = dateFormatter.format(new Date());
		System.out.println("exportToCSV");
		String headerKey = "Content-Disposition";
		String headerValue = "attachment; filename=products_" + currentDateTime + ".csv";
		response.setHeader(headerKey, headerValue);
		System.out.println("exportToCSV 1 ");
		List<Product> listProducts = productService.getProductList();
		System.out.println("exportToCSV 2 ");
		ICsvBeanWriter csvWriter = new CsvBeanWriter(response.getWriter(), CsvPreference.STANDARD_PREFERENCE);
		String[] csvHeader = { "Product Id", "Product Name", "Product Price", "Product Quantity", "Product Description",
				"Product Type" };
		String[] nameMapping = { "productId", "productName", "productPrice", "productDesc", "productQuantity",
				"productType" };
		System.out.println("exportToCSV 3");
		csvWriter.writeHeader(csvHeader);

}
}