package ru.university.visacenter.filter;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "Параметры фильтрации документов заявителей")
public class ApplicationDocumentFilter extends BaseFilter {


}
