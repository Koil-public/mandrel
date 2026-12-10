package net.mandrel.docIndex;

import net.mandrel.Mandrel;
import net.mandrel.docIndex.tasks.DocIndexTask;
import net.mandrel.docIndex.tasks.DocIndexValidateTask;
import org.gradle.api.Plugin;
import org.gradle.api.Project;

public final class DocIndexPlugin implements Plugin<Project> {
    @Override
    public void apply(Project project) {
        project.getTasks().register("docIndex", DocIndexTask.class, task -> {
            task.setGroup(Mandrel.TASK_GROUP);
            task.setDescription("Generates the project documentation index.");
            task.getProjectDirectory().set(project.getLayout().getProjectDirectory());
        });

        project.getTasks().register("docIndexValidate", DocIndexValidateTask.class, task -> {
            task.setGroup(Mandrel.TASK_GROUP);
            task.setDescription("Validates the generated documentation index.");
            task.getProjectDirectory().set(project.getLayout().getProjectDirectory());
        });
    }
}
