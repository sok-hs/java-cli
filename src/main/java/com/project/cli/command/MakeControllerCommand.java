package com.project.cli.command;

import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Command(
        name = "make:controller",
        description = "Create a new controller",
        mixinStandardHelpOptions = true
)
public class MakeControllerCommand implements Runnable {
    @Parameters(
            index = "0",
            description = "Controller name"
    )
    private String name;

    @Option(
            names = {"-p", "--package"},
            description = "Base package (default: com.example.controller)",
            defaultValue = "com.project.cli.controller"
    )
    private String basePackage;

    @Override
    public void run() {
        String className = name.endsWith("Controller") ? name : name + "Controller";
        String packagePath = basePackage.replace(".", "/");

        String content = generateControllerContent(className, basePackage);

        try {
            Path filePath = Paths.get("src/main/java/" + packagePath + "/" + className + ".java");
            Files.createDirectories(filePath.getParent());
            Files.writeString(filePath, content);

            System.out.println(" ✅ Controller created successfully!");
            System.out.println("    -> " + filePath);
        } catch (IOException e) {
            System.err.println(" ❌ Failed to create controller: " + e.getMessage());
        }
    }

    private String generateControllerContent(String className, String basePackage) {
        String route = className.toLowerCase().replace("controller", "");
        return """
            package %s;

            import org.springframework.web.bind.annotation.RequestMapping;
            import org.springframework.web.bind.annotation.RestController;
            import org.springframework.web.bind.annotation.GetMapping;
            import org.springframework.http.ResponseEntity;

            @RestController
            @RequestMapping("/api/%s")
            public class %s {

                @GetMapping
                public ResponseEntity<String> index() {
                    return ResponseEntity.ok("Hello from %s");
                }
            }
            """.formatted(basePackage, route, className, className);

    }

}
