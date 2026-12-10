package net.mandrel;

import net.mandrel.docIndex.DocIndexPlugin;
import org.gradle.api.Plugin;
import org.gradle.api.Project;

public final class MandrelPlugin implements Plugin<Project> {
    @Override
    public void apply(Project project) {
        new DocIndexPlugin().apply(project);
    }
}
