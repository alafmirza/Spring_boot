package com.jpa;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.jpa.dao.userRepository;
import com.jpa.entity.User;

@SpringBootApplication
public class JpaDbApplication {

	public static void main(String[] args) {
		  ApplicationContext context = SpringApplication.run(JpaDbApplication.class, args);
		userRepository userRepository =  context.getBean(userRepository.class);
		 
		
		//create operation 
		//create single and multiple 
		
//	User user1 = new User();
//	user1.setID(8);
//	user1.setName("alaf");
//	user1.setCity("mumbai");
//	
//	User  user2 = new User();
//	user2.setID(9);
//	user2.setName("baig");
//	user2.setCity("pune");
//	
//	List<User> list1 = List.of(user1,user2);
//	
//	  Iterable<User> itr1 = userRepository.saveAll(list1);
//	  
//	  System.out.println(itr1);
//	
//	
//		itr1.forEach(e->{
//			System.out.println(e);
//		});
//		
//		
//		//update Opertion
//		
//		
//	    Optional<User> user10 =  userRepository.findById(6);
//	    
//	  User u1 =  user10.get();
//	  u1.setName("mirzaalaf");
//	  userRepository.save(u1);
//	  
//	   
//		
//		// single read
//		
//	Optional<User> op=	userRepository.findById(2);
//	User u10 =	op.get();
//		System.out.println(u10);
//		
//		//multiple read 
//		
//    List<User> itr	= userRepository.findAll();
//	
//	itr.forEach(e->{
//		System.out.println(e);
//	});
//	
//	
//		//single delete operation
//		
//         	
//		
//
//	
//	
//	userRepository.deleteById(2);
//	
//	userRepository.deleteAll();
//		
		
		
//         List<User> op =  userRepository.findByName("ab");
//         
//	      
//           System.out.println(op);
		
	
	}

}
