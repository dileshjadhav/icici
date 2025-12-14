package com.exampleoficici.exampleicici;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import com.exampleoficici.exampleicici.classes.Student;

@SpringBootApplication
@ComponentScan(basePackages = {"com.exampleoficici","packages"})
public class ExampleiciciApplication  implements CommandLineRunner{
    
	@Autowired
	Student s;
    
    
	@Autowired
	String n;
    
	@Autowired
	LocalDate l;
	public static void main(String[] args) {
		SpringApplication.run(ExampleiciciApplication.class, args);

		// Student obj = new Student();
		// obj.id = 1;
		// obj.name = "dilu";
		// System.out.println(obj.id);
		// System.out.println(obj.name);
		
	    

		
	}

	@Override
	public void run(String... args) throws Exception {
		
		
		    s.print();
			System.out.println(n);
			System.out.println(l);
	}

	
	    

}
