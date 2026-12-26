package com.benben.dome.settings.permission.bean;

public class PermissionItem {

    private String[] permissionGroup;
    private String name;
    private String description;

    private boolean isGranted;

    public boolean isGranted() {
        return isGranted;
    }

    public void setGranted(boolean granted) {
        isGranted = granted;
    }

    public String[] getPermissionGroup() {
        return permissionGroup;
    }

    public void setPermissionGroup(String[] permissionGroup) {
        this.permissionGroup = permissionGroup;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
