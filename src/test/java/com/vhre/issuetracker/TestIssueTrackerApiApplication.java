package com.vhre.issuetracker;

import org.springframework.boot.SpringApplication;

public class TestIssueTrackerApiApplication {

	public static void main(String[] args) {
		SpringApplication.from(IssueTrackerApiApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
