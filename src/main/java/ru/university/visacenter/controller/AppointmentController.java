package ru.university.visacenter.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.university.visacenter.dto.AppointmentDto;
import ru.university.visacenter.filter.AppointmentFilter;
import ru.university.visacenter.mapper.AppointmentMapper;
import ru.university.visacenter.model.Appointment;
import ru.university.visacenter.service.AppointmentService;
import java.util.List;

@RestController
@RequestMapping("/api/appointments")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Записи на приём", description = "Управление записями на приём в визовом центре")
public class AppointmentController extends BaseController<Appointment, AppointmentDto, AppointmentFilter> {

    private final AppointmentService appointmentService;
    private final AppointmentMapper appointmentMapper;

    @Override
    protected AppointmentService getService() {
        return appointmentService;
    }

    @Override
    protected AppointmentMapper getMapper() {
        return appointmentMapper;
    }

    @GetMapping("/today")
    public ResponseEntity<List<AppointmentDto>> getTodayAppointments() {
        log.info("Запрос записей на сегодня");
        AppointmentFilter filter = new AppointmentFilter();
        filter.setDateFrom(java.time.LocalDate.now());
        filter.setDateTo(java.time.LocalDate.now());

        List<Appointment> appointments = getService().filter(filter);
        return ResponseEntity.ok(getMapper().toDtoList(appointments));
    }

    @GetMapping("/{id}")
    @Override
    public ResponseEntity<AppointmentDto> getById(@PathVariable Integer id) {
        return super.getById(id);
    }

    // ==================== СПЕЦИАЛЬНЫЕ ЗАПРОСЫ 5.4 ====================

    @GetMapping("/special/5.4.1/appointments-basic")
    @Operation(summary = "5.4.1 Вывести все записи на прием с датой, временем и номером окна")
    public ResponseEntity<List<Object[]>> getQuery5_4_1() {
        log.info("Выполнение запроса 5.4.1: основные данные записей");
        List<Appointment> appointments = appointmentService.getAll();
        List<Object[]> result = appointments.stream()
                .map(a -> new Object[]{
                        a.getAppointmentDate(),
                        a.getAppointmentTime(),
                        a.getWindowNumber()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.4.2/appointments-schedule")
    @Operation(summary = "5.4.2 Вывести расписание приемов")
    public ResponseEntity<List<Object[]>> getQuery5_4_2() {
        log.info("Выполнение запроса 5.4.2: расписание");
        List<Appointment> appointments = appointmentService.getAll();
        List<Object[]> result = appointments.stream()
                .map(a -> new Object[]{
                        a.getAppointmentDate(),
                        a.getAppointmentTime(),
                        a.getWindowNumber(),
                        a.getAppointmentType()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.4.3/appointments-primary")
    @Operation(summary = "5.4.3 Вывести записи на прием с типом Первичная подача")
    public ResponseEntity<List<Object[]>> getQuery5_4_3() {
        log.info("Выполнение запроса 5.4.3: первичные подачи");
        List<Appointment> appointments = appointmentService.findByPrimarySubmission();
        List<Object[]> result = appointments.stream()
                .map(a -> new Object[]{
                        a.getAppointmentDate(),
                        a.getAppointmentTime(),
                        a.getWindowNumber(),
                        a.getAppointmentType()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.4.4/appointments-sorted")
    @Operation(summary = "5.4.4 Вывести записи на прием, отсортированные по дате и времени")
    public ResponseEntity<List<Object[]>> getQuery5_4_4() {
        log.info("Выполнение запроса 5.4.4: записи по дате и времени");
        List<Appointment> appointments = appointmentService.findAllSortedByDateTime();
        List<Object[]> result = appointments.stream()
                .map(a -> new Object[]{
                        a.getAppointmentDate(),
                        a.getAppointmentTime(),
                        a.getWindowNumber()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

    @GetMapping("/special/5.4.5/appointments-with-notes")
    @Operation(summary = "5.4.5 Найти все записи, в примечаниях которых есть слово документ")
    public ResponseEntity<List<Object[]>> getQuery5_4_5() {
        log.info("Выполнение запроса 5.4.5: записи с упоминанием документа");
        List<Appointment> appointments = appointmentService.findByNotesContainingDocument();
        List<Object[]> result = appointments.stream()
                .map(a -> new Object[]{
                        a.getAppointmentDate(),
                        a.getEmployeeNotes(),
                        a.getAppointmentType()
                })
                .toList();
        return ResponseEntity.ok(result);
    }

}