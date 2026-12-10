package net.mandrel.docIndex;

import net.mandrel.docIndex.tasks.DocIndexTask;
import net.mandrel.docIndex.tasks.DocIndexValidateTask;
import org.gradle.api.Plugin;
import org.gradle.api.Project;

public final class DocIndexPlugin implements Plugin<Project> {
    @Override
    public void apply(Project project) {
        DocIndexExtension extension = project.getExtensions()
                .create("docIndex", DocIndexExtension.class);

        project.getTasks().register("docIndex", DocIndexTask.class, task -> {
            task.setGroup("documentation");
            task.setDescription("Generates the project documentation index.");
            task.getProjectDirectory().set(project.getLayout().getProjectDirectory());
        });

        project.getTasks().register("docIndexValidate", DocIndexValidateTask.class, task -> {
            task.setGroup("verification");
            task.setDescription("Validates the generated documentation index.");
            task.getProjectDirectory().set(project.getLayout().getProjectDirectory());
        });
    }
}
