package com.employeeaudit.secure_logs.config;

// Central place to store fixed credentials and role names used for basic authentication in tests/Postman.
public final class SecurityConstants {

    private SecurityConstants() {}

    // Role names
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_MANAGER = "MANAGER";
    public static final String ROLE_EDITOR = "EDITOR";
    public static final String ROLE_READER = "READER";

    // Fixed credentials (username:password) to be provided in Basic Auth header in Postman.
    // NOTE: These are constants for development/demo only. Do not use in production.
    public static final String ADMIN_USERNAME = "admin_user";
    public static final String ADMIN_PASSWORD = "admin_pass";

    public static final String MANAGER_USERNAME = "manager_user";
    public static final String MANAGER_PASSWORD = "manager_pass";

    public static final String EDITOR_USERNAME = "editor_user";
    public static final String EDITOR_PASSWORD = "editor_pass";

    public static final String READER_USERNAME = "reader_user";
    public static final String READER_PASSWORD = "reader_pass";
}

