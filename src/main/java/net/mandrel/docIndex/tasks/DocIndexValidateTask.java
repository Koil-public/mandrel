package net.mandrel.docIndex.tasks;

import net.mandrel.docIndex.DocIndexMain;
import org.gradle.api.DefaultTask;
import org.gradle.api.tasks.InputDirectory;
import org.gradle.api.tasks.PathSensitive;
import org.gradle.api.tasks.PathSensitivity;
import org.gradle.api.tasks.TaskAction;
import org.gradle.api.file.DirectoryProperty;

public abstract class DocIndexValidateTask extends DefaultTask {

    @InputDirectory
    @PathSensitive(PathSensitivity.RELATIVE)
    public abstract DirectoryProperty getProjectDirectory();

    @TaskAction
    public void validate() throws Exception {
        DocIndexMain.run(
                getProjectDirectory().get().getAsFile().toPath(),
                true
        );
    }
}
