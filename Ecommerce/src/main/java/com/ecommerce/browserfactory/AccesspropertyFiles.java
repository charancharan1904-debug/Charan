package com.ecommerce.browserfactory;

import java.io.FileInputStream;

public class AccesspropertyFiles {
	public properites prop;
	public AccesspropertyFiles() {
	FileInputStream fis =new FileInputStream("./src/test/java/com/ecommerce/basetest/BaseTest.java");
	prop = new properties();
	prop.load(fis);

}
}