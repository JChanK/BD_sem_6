package ru.university.visacenter.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class BackupInfoDto {

    private String filename;
    private String size;
    private LocalDateTime createdAt;
    private boolean isDownloadable;
}
