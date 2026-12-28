package com.springsecurity.demo.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

public enum Role {
    ADMIN(Set.of(Permission.WEATHER_DELETE, Permission.WEATHER_WRITE, Permission.WEATHER_READ)),
    USER(Set.of(Permission.WEATHER_READ));

    private final Set<Permission> permissionSet;

    Role(Set<Permission> permissionSet) {
        this.permissionSet = permissionSet;
    }

    public Set<Permission> getPermissionSet(){
        return permissionSet;
    }
}
