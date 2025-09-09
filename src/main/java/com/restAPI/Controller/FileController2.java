package com.restAPI.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.restAPI.Helper.FileUpload;

@RestController
public class FileController2 {
	
	@Autowired
	FileUpload fileupload;

	@PostMapping("upload-file")
	
	public ResponseEntity<String> uploadfile(@RequestParam("file") MultipartFile file) {
		
		try {
			
			
			if(file.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("file is empty");
			}
			
			//file uploading code
			
			
		boolean f=	fileupload.fileUpload(file);
			
			if(f==true) {
				
				return ResponseEntity.ok(ServletUriComponentsBuilder.fromCurrentContextPath().path("/images/").path(file.getOriginalFilename()).toUriString());
			}
			
			
			
			
			
			
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("something went wrong");	
		
		
		
	
	}
	
	
	
}
