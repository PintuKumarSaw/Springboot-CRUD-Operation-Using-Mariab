package com.example.bankdetails;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class myController {
	@Autowired
	BankRepository brepo;
	
	@RequestMapping("/")
	public String test()
	{
		return "Welcome to BanK Server";
	}
	
	
	//Data Insert By method in DB
		@RequestMapping("/save")
		public String save()
		{
			Bank b=new Bank();
			b.setName("Pintu Kumar");
			b.setAddress("PandeyBara");
			b.setPhoneno(95084176);
			b.setAccountNo(45644894);
				
			
			brepo.save(b);
			return "Data Saved in DB";
			
		}
		
//		Data insert By Postman  in DB
		@RequestMapping("/post/insert")
		public String insertData(@RequestBody Bank b)
		{
			brepo.save(b);
			return "Data Saved By Postman";
		}
		
//		fetch all data From DB
		@RequestMapping("/all")
		public List<Bank> showData()
		{
			return brepo.findAll();
		} 
		
	// Fetch Single Data By Id 	 FRom DB
		@RequestMapping("/{id}")
		public Optional<Bank> byId(@PathVariable int id)
		{
			
			return brepo.findById(id);
		}
		
//		Delete Data By Id from DB
		@RequestMapping("/del/{id}")
		public String deleteId(@PathVariable int id)
		{
			brepo.deleteById(id);
			return "Data Deleted Sucessfully";
		}
//		Delete all Data from DB
		@RequestMapping("/delall")
		public String deleteId()
		{
			brepo.deleteAll();
			return "Data Deleted Sucessfully";
		}
		
//Put Method  And using update
		@PutMapping("/put/{id}")
		public Bank allUpdate (@PathVariable int id,@RequestBody Bank bk)// by client i.e postman
		{
			Bank bank = brepo.findById(id).get();// from database 
			bank.setName(bk.getName());
			bank.setAddress(bk.getAddress());
			bank.setAccountNo(bk.getAccountNo());
			bank.setPhoneno(bk.getPhoneno());
			brepo.save(bank);
			return bank;				
		}
		
		//Patch Method  And using update and selected data
				@PatchMapping("/patch/{id}")
				public Bank particularUpdate (@PathVariable int id,@RequestBody Bank bk)// by client i.e postman
				{
//	THIS IS Well Working EXAMPLE INTO	THE POSTMAN VERY IMPORTANT	
		// for changing both phone ad account no both method must be used
		//use only those methods which are update table
		// if name is not used into postman it will  not change the fields note this 
		// We can update as many but not all fields note this is patch mapping 			
					
					Bank bank = brepo.findById(id).get();// from database 
//					bank.setName(bk.getName());
//					bank.setAddress(bk.getAddress());
					bank.setAccountNo(bk.getAccountNo());
					bank.setPhoneno(bk.getPhoneno());
					brepo.save(bank);
					return bank;			// type of is bank is Optional	
				}
}
