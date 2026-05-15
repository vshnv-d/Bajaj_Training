package com.training.org;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

public class MainClass {

	public static void main(String[] args) throws SecurityException, IOException {
		FileHandler fileHandler = new FileHandler("myLog.txt");
		SimpleFormatter formatter = new SimpleFormatter();
			fileHandler.setFormatter(formatter);
			Logger logger=Logger.getLogger("MyLog");
			logger.addHandler(fileHandler);
			logger.info("This is a log message");
		
//		logger.info("Hello World");
//		logger.warn("Warning!");
		
		

	}

}
