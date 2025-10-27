package com.backendChallenge;

import org.springframework.boot.SpringApplication;

public class TestBackendChallengeApplication {

	public static void main(String[] args) {
		SpringApplication.from(BackendChallengeApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
