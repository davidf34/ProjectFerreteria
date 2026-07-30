package com.ferreteriajpa.ferreteriajpa;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.ferreteriajpa.ferreteriajpa.Entity.Articulos;
import com.ferreteriajpa.ferreteriajpa.Repository.Repo_Articulos;

@SpringBootApplication
public class FerreteriajpaApplication implements CommandLineRunner{

	@Autowired
	private Repo_Articulos repo;

	public static void main(String[] args) {
		SpringApplication.run(FerreteriajpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Aplicacion iniciada correctamente");
		List<Articulos> articulos = repo.findAll();
		articulos.stream().forEach(articulos1 -> System.out.println(articulos1));
	}

	
}
