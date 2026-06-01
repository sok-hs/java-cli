package com.project.cli.command;

import picocli.CommandLine.Command;

@Command(
        name = "sb",
        description = "Spring Boot Custom CLI Tool",
        mixinStandardHelpOptions = true,
        version = "1.0.0",
        subcommands = {
                // You can also declare subcommands here if you prefer
        }
)
public class MainCommand implements Runnable {
    @Override
    public void run() {
        // This runs when user types just "sb" with no subcommand
        System.out.println("Spring Boot CLI Tool");
        System.out.println("Use --help to see available commands");
    }
}
