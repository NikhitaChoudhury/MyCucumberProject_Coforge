package utils;

import java.io.*;
import java.util.*;
import java.util.List;

public class CsvReader {

	public static List<String[]> read(String filePath) throws Exception{
		List<String[]> data = new ArrayList<>();
		
		
		String path = System.getProperty("user.dir")+"src/test/res/testData/formData.csv";
		BufferedReader br = new BufferedReader(new FileReader(path));
		
		String line;
		
		while((line= br.readLine()) != null) {
			data.add(line.split(","));
		}
		
		br.close();
		return data;
	}
}
