package com.project.cli;

import com.project.cli.command.MainCommand;
import com.project.cli.command.MakeControllerCommand;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import picocli.CommandLine;
import picocli.CommandLine.IFactory;

@SpringBootApplication
public class CliApplication implements CommandLineRunner {

	private final IFactory factory;

	public CliApplication(IFactory factory) {
		this.factory = factory;
	}

	public static void main(String[] args) {
		SpringApplication.run(CliApplication.class, args);
	}

	@Override
	public void run(String... args) {
		CommandLine commandLine = new CommandLine(new MainCommand(), factory);

		commandLine.addSubcommand(new MakeControllerCommand());
				// .addSubcommand(new MakeServiceCommand())

		int exitCode = commandLine.execute(args);
		System.exit(exitCode);
	}

}
