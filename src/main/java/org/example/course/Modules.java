package org.example.course;

public class Modules {
    private final String moduleTitle;
    private final String moduleDuration;

    public Modules(String moduleTitle, String moduleDuration) {
        this.moduleTitle = moduleTitle;
        this.moduleDuration = moduleDuration;
    }

    public String getModuleTitle() {
        return moduleTitle;
    }

    public String getModuleDuration() {
        return moduleDuration;
    }

}
