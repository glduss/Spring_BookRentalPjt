package com.office.library.book.admin.util;

import java.io.File;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadFileService {

	final private String CLASS_NAME = "[UploadFileService]";
	
	public String upload(MultipartFile file) {
		System.out.println(CLASS_NAME.concat("upload()"));
		
		boolean result = false;
		
		// abc.jpg
		
		// File 저장
		String fileOriName = file.getOriginalFilename();		// abc.jpg
		String fileExtension =fileOriName.substring(
						fileOriName.lastIndexOf("."), fileOriName.length());	// .jpg
		String uploadDir = "/Users/leejaesung/upload/";
		
		UUID uuid = UUID.randomUUID();	// asd123f-sdavf142-wqef21f-123asd-121dsad
		String uniqueName = uuid.toString().replaceAll("-", "");	//asd123fsdavf142wqef21f123asd121dsad
		
		File saveFile = new File(uploadDir + uniqueName + fileExtension);
		
		if (!saveFile.exists()) {
			saveFile.mkdirs();
		}
		
		try {
			file.transferTo(saveFile);
			result = true;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if (result) {
			System.out.println(CLASS_NAME.concat("FILE UPLOAD SUCCESS!!"));
			
			return uniqueName + fileExtension;
			
		} else {
			System.out.println(CLASS_NAME.concat("FILE UPLOAD FAIL!!"));
			
			return null;
			
		}
		
	}
	
}
