package com.example.gradle;

import org.gradle.api.DefaultTask;
import org.gradle.api.file.ConfigurableFileCollection;
import org.gradle.api.file.RegularFileProperty;
import org.gradle.api.tasks.CacheableTask;
import org.gradle.api.tasks.InputFiles;
import org.gradle.api.tasks.OutputFile;
import org.gradle.api.tasks.TaskAction;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Collections;
import java.util.Set;

// @CacheableTask
public abstract class JarCount extends DefaultTask {
    // Use ConfigurableFileCollection to express you want to add arbitrary many files or folder
    // to the input, also with @InputFiles annotation like so.
    // Different annotations are used for different types such as:
    // RegularFileProperty: <- @InputFile
    // DirectoryProperty: <- @InputDirectory

    @InputFiles
    public abstract ConfigurableFileCollection getAllJars();

    // Now for the output
    @OutputFile
    public abstract RegularFileProperty getCountFile();

    // Task action
    @TaskAction
    public void doCount() throws IOException {
        Set<File> jarFiles = getAllJars().getFiles();
        int count = jarFiles.size();
        File out = getCountFile().get().getAsFile();
        Files.write(out.toPath(), Collections.singleton("" + count));
    }
}
