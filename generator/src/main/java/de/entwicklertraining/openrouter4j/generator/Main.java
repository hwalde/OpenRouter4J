package de.entwicklertraining.openrouter4j.generator;

import org.openapitools.codegen.ClientOptInput;
import org.openapitools.codegen.DefaultGenerator;
import org.openapitools.codegen.config.CodegenConfigurator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/** Regenerates the fluent core: {@code Main <generator dir> <java source root>}. Same input, same output. */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) throws Exception {
        Path home = Path.of(args[0]).toAbsolutePath();
        Path sources = Path.of(args[1]).toAbsolutePath();
        System.setProperty("fluent.config", home.toString());
        System.setProperty("fluent.sources", sources.resolve("de/entwicklertraining/openrouter4j").toString());
        Path work = Files.createTempDirectory("openrouter4j-generator");
        try {
            Path spec = work.resolve("spec.json");
            SpecPrep.main(new String[]{home.resolve("spec/openapi.json").toString(),
                    home.resolve("overlay.json").toString(), home.resolve("spec/released.json").toString(),
                    spec.toString()});
            ClientOptInput input = new CodegenConfigurator()
                    .setInputSpec(spec.toString())
                    .setOutputDir(work.resolve("out").toString())
                    .setGeneratorName(FluentCodegen.class.getName())
                    .setTemplateDir(home.resolve("src/main/resources/fluent").toString())
                    .setApiPackage(FluentCodegen.API)
                    .setModelPackage(FluentCodegen.MODEL)
                    .addInlineSchemaOption("SKIP_SCHEMA_REUSE", "true")
                    .addAdditionalProperty("hideGenerationTimestamp", "true")
                    .addAdditionalProperty("openApiNullable", "false")
                    .toClientOptInput();
            DefaultGenerator generator = new DefaultGenerator();
            generator.setGenerateMetadata(false);
            generator.opts(input).generate();
            Path generated = work.resolve("out/src/main/java");
            ((FluentCodegen) input.getConfig()).writeEndpoints(generated);
            String root = FluentCodegen.API.replace('.', '/');
            tidy(generated.resolve(root));
            delete(sources.resolve(root));
            copy(generated.resolve(root), sources.resolve(root));
            copy(home.resolve("src/main/runtime"), sources.resolve(root));
            // the input of this generation; becomes spec/released.json when it is released
            Files.createDirectories(home.resolve("target"));
            Files.copy(spec, home.resolve("target/generated-from.json"), StandardCopyOption.REPLACE_EXISTING);
        } finally {
            delete(work);
        }
    }

    /** Removes the empty halves of operations that have a handwritten request, and trailing blanks. */
    private static void tidy(Path dir) throws IOException {
        for (Path f : files(dir)) {
            String s = Files.readString(f);
            if (s.isBlank()) {
                Files.delete(f);
                continue;
            }
            // a field base class does not carry the name of its operation
            Matcher m = Pattern.compile("(?m)^public (?:final |abstract )*class (\\w+)").matcher(s);
            if (!m.find()) {
                throw new IllegalStateException("no class in " + f);
            }
            Files.delete(f);
            Files.writeString(f.resolveSibling(m.group(1) + ".java"), s.replaceAll("[ \\t]+(?=\\R)", "").replaceAll("\\R{3,}", "\n\n").strip() + "\n");
        }
    }

    private static List<Path> files(Path dir) throws IOException {
        try (Stream<Path> s = Files.walk(dir)) {
            return s.filter(Files::isRegularFile).toList();
        }
    }

    private static void copy(Path from, Path to) throws IOException {
        for (Path f : files(from)) {
            Path target = to.resolve(from.relativize(f).toString());
            Files.createDirectories(target.getParent());
            Files.copy(f, target);
        }
    }

    private static void delete(Path dir) throws IOException {
        if (!Files.exists(dir)) {
            return;
        }
        try (Stream<Path> s = Files.walk(dir)) {
            for (Path p : s.sorted((a, b) -> b.compareTo(a)).toList()) {
                Files.delete(p);
            }
        }
    }
}
