package org.example.course;

public class Modules {
    private String moduleTitle;
    private String moduleDuration;

    public Modules(String moduleTitle, String moduleDuration) {
        this.moduleTitle = moduleTitle;
        this.moduleDuration = moduleDuration;
    }

    public String getModuleTitle() {
        return moduleTitle;
    }

    public void setModuleTitle(String moduleTitle) {
        this.moduleTitle = moduleTitle;
    }

    public String getModuleDuration() {
        return moduleDuration;
    }

    public void setModuleDuration(String moduleDuration) {
        this.moduleDuration = moduleDuration;
    }
}
