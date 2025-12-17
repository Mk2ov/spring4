package com.example;

import com.example.config.HibernateConfig;
import com.example.entity.*;
import com.example.repository.ComputerRepository;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;
import java.util.Optional;

public class Main {
	public static void main(String[] args) {
		AnnotationConfigApplicationContext context =
				new AnnotationConfigApplicationContext(HibernateConfig.class);

		ComputerRepository repo = context.getBean(ComputerRepository.class);

		System.out.println(">>> Creating Computer...");

		Computer pc = new Computer("Gaming Beast Case");

		pc.setProcessor(new Processor("Intel i9"));

		pc.addDisk(new HardDisk("Samsung", 1000));
		pc.addDisk(new HardDisk("Seagate", 2000));

		pc.addGame(new Game("Cyberpunk 2077"));
		pc.addGame(new Game("Minecraft"));

		repo.save(pc);
		Long id = pc.getId();
		System.out.println("Saved with ID: " + id);


		System.out.println("\n>>> Reading form DB...");

		Computer foundPc = repo.findById(id).orElseThrow();
		System.out.println("Found: " + foundPc);
		System.out.println("Processor (Eager): " + foundPc.getProcessor().getModel());

		System.out.println("\n>>> Updating...");
		foundPc.setProcessor(new Processor("AMD Ryzen 9"));
		repo.save(foundPc);

		System.out.println("\n>>> Deleting...");

		context.close();
	}
}