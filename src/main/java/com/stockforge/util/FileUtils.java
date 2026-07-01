package com.stockforge.util;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Deprecated(forRemoval = true)
public class FileUtils {
	
	private static final Logger fLogger = LogManager.getLogger(FileUtils.class);
	
	public static void getFileProperties(String filename) {
		
		File file = new File(filename);
	
		String file_name = "File name :" + file.getName();
        System.out.println(file_name);
        fLogger.debug(file_name);
        
        String path = "Path: " + file.getPath();
        System.out.println(path);
        fLogger.debug(path);
        
        String absPath = "Absolute path:" + file.getAbsolutePath();
        System.out.println(absPath);
        fLogger.debug(absPath);
        
        String parent = "Parent:" + file.getParent();
        System.out.println(parent);
        fLogger.debug(parent);
        
        String isExist = "Exists :" + file.exists();
        System.out.println(isExist);
        fLogger.debug(isExist);

        if (file.exists()) {
        	
        	String isW = "Is writable:" + file.canWrite();
            System.out.println(isW);
            fLogger.debug(isW);
            
            String isR = "Is readable" + file.canRead();
            System.out.println(isR);
            fLogger.debug(isR);
            
            String isD = "Is a directory:" + file.isDirectory();
            System.out.println(isD);
            fLogger.debug(isD);
            
            String size = "File Size in bytes " + file.length();
            System.out.println(size);
            fLogger.debug(size);
        }
		
	}
	
	public static Map<String,String> parseProperties(String fname) {
		
		Map<String,String> hashMap = new HashMap<>();
		
        File file = new File(fname);
        Scanner sc = null;
        try {
            sc = new Scanner(file);
            //sc.useDelimiter("=|\\R");
            sc.useDelimiter("\\s*=\\s*|\\s*\\R\\s*");
            fLogger.debug("using delimiter : sc.useDelimiter(\"\\s*=\\s*|\\s*\\R\\s*\")");
            while(sc.hasNext()) {
                String key =  sc.next();
                String value = sc.next();
                System.out.println("key = "+key+" -> "+"value = "+value);
                fLogger.debug("key = "+key+" -> "+"value = "+value);
                hashMap.put(key,value);
            }
        }
        catch (Exception e){
        	
            System.out.println("something went wrong with file");
            fLogger.error("something went wrong with file", e);

        }
        finally {
            sc.close();
        }
		
		return hashMap;
		
	}

}
