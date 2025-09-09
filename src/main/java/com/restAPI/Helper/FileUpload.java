package com.restAPI.Helper;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class FileUpload {

	
	public boolean fileUpload(MultipartFile f) {
		
	
		try {
			//static path
	
//  final String upload_dir ="C:\\Users\\ALAF MIRZA\\Documents\\workspace-spring-tools-for-eclipse-4.31.0.RELEASE\\restAPIs\\src\\main\\resources\\static\\images";
			
			
//dynamic path
			
	    final String upload_dir = new ClassPathResource("static/images/").getFile().getAbsolutePath();
	
			

			
		    
			// read,  write(FolderPath//filename), option
            
    Files.copy(f.getInputStream(), Paths.get(upload_dir+File.separator+f.getOriginalFilename()),StandardCopyOption.REPLACE_EXISTING );
    
			
				
		} catch (Exception e) {
		e.printStackTrace();
		}
		
		
		
		return true;
	}
	

	
	
	
}
