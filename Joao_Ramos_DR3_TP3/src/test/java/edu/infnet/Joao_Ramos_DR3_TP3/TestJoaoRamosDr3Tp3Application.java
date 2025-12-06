package edu.infnet.Joao_Ramos_DR3_TP3;

import org.springframework.boot.SpringApplication;

public class TestJoaoRamosDr3Tp3Application {

	public static void main(String[] args) {
		SpringApplication.from(JoaoRamosDr3Tp3Application::main).with(TestcontainersConfiguration.class).run(args);
	}

}
