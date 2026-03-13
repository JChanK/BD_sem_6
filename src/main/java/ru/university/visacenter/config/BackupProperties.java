package ru.university.visacenter.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app.backup")
@Data
public class BackupProperties {

    private String dir = "backups";
    private String pgDumpPath = "pg_dump";
    private int maxBackups = 3;
    private String dbHost = "localhost";
    private String dbPort = "5432";
    private String dbName = "postgres";
    private String dbSchema = "visa_center";
}