package ru.university.visacenter.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.university.visacenter.dto.ApplicationDocumentDto;
import ru.university.visacenter.filter.ApplicationDocumentFilter;
import ru.university.visacenter.mapper.ApplicationDocumentMapper;
import ru.university.visacenter.model.ApplicationDocument;
import ru.university.visacenter.service.ApplicationDocumentService;

@RestController
@RequestMapping("/api/application-documents")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Документы-заявители", description = "Связующая таблица")
public class ApplicationDocumentController extends
        BaseController<ApplicationDocument, ApplicationDocumentDto, ApplicationDocumentFilter> {

    private final ApplicationDocumentService applicationDocumentService;
    private final ApplicationDocumentMapper applicationDocumentMapper;

    @Override
    protected ApplicationDocumentService getService() {
        return applicationDocumentService;
    }

    @Override
    protected ApplicationDocumentMapper getMapper() {
        return applicationDocumentMapper;
    }

    
}
