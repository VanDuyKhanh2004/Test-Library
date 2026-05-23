package com.thayhoang.quanly.infrastructure.db;

import java.nio.file.Files;
import java.nio.file.Path;

public final class DatabaseConfig {
    private static final Path PROJECT_ROOT = locateProjectRoot();
    private static final Path DATA_DIRECTORY = PROJECT_ROOT.resolve("data");
    private static final Path DATABASE_FILE = DATA_DIRECTORY.resolve("library.db");
    private static final String JDBC_URL = "jdbc:sqlite:" + DATABASE_FILE.toAbsolutePath();

    private DatabaseConfig() {
    }

    public static Path dataDirectory() {
        return DATA_DIRECTORY;
    }

    public static Path databaseFile() {
        return DATABASE_FILE;
    }

    public static Path projectRoot() {
        return PROJECT_ROOT;
    }

    public static String jdbcUrl() {
        return JDBC_URL;
    }

    private static Path locateProjectRoot() {
        Path currentDirectory = Path.of(System.getProperty("user.dir")).toAbsolutePath().normalize();

        while (currentDirectory != null) {
            Path srcDirectory = currentDirectory.resolve("src");
            Path libDirectory = currentDirectory.resolve("lib");
            if (Files.isDirectory(srcDirectory) && Files.isDirectory(libDirectory)) {
                return currentDirectory;
            }

            currentDirectory = currentDirectory.getParent();
        }

        return Path.of(System.getProperty("user.dir")).toAbsolutePath().normalize();
    }
}
