package com.DemoWebShop.Fileutility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {
	public String getDataFromProperties(String key) throws Throwable{
		FileInputStream fi=new FileInputStream("./src/main/resources/Data/commondata.properties");
		Properties p=new Properties();
		p.load(fi);
		String data=p.getProperty(key);
		return data;
	}
	public String getimage() {
		 File f=new File("./src/test/resources/image/image_c66f44fe.jpg");
         String photo = f.getAbsolutePath();
		 return photo;
	}

}
