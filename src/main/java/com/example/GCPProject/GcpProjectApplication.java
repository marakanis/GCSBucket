package com.example.GCPProject;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GcpProjectApplication implements CommandLineRunner {

    private final GCSBucket gcsBucket;

    public GcpProjectApplication(GCSBucket gcsBucket){
        this.gcsBucket = gcsBucket;
    }

	public static void main(String[] args) {
		SpringApplication.run(GcpProjectApplication.class, args);
        System.out.println("Hello, Main Page");
	}

    @Override
    public void run(String... args) throws Exception {
        gcsBucket.listAllBuckets();
    }

}
