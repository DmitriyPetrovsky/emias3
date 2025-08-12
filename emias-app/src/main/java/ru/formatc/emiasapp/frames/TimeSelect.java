package ru.formatc.emiasapp.frames;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H5;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import ru.formatc.emiasapp.model.CreateAppointmentDto;
import ru.formatc.emiasapp.model.inquiryPurpose.InquiryPurposeDto;
import ru.formatc.emiasapp.model.record.AppointmentResponse;
import ru.formatc.emiasapp.model.shedule.AvailableResourceResponse;
import ru.formatc.emiasapp.service.DataTransferService;
import ru.formatc.emiasapp.service.NewRecord;


import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Route("/timeselect")
@PageTitle("Выбор времени")
public class TimeSelect extends VerticalLayout {
    private final DataTransferService transferService;
    private final NewRecord newRecord;
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

    public TimeSelect(DataTransferService transferService, NewRecord newRecord) {
        this.transferService = transferService;
        this.newRecord = newRecord;
        initView();
    }

    private void initView() {
        if (transferService.getPolice() != null && transferService.getDoctor() != null) {
            AvailableResourceResponse freeTime = newRecord.getDoctorsFreeTime(
                    transferService.getEiToken(),
                    transferService.getPolice(),
                    transferService.getDoctor()
            );

            List<AvailableResourceResponse.ScheduleOfDay> scheduleOfDay = freeTime.getPayload().getScheduleOfDay();

            for (AvailableResourceResponse.ScheduleOfDay daySchedule : scheduleOfDay) {
                H5 dayHeader = new H5(daySchedule.getDate());
                add(dayHeader);

                FlexLayout buttonLayout = new FlexLayout();
                buttonLayout.setFlexDirection(FlexLayout.FlexDirection.ROW);
                buttonLayout.setFlexWrap(FlexLayout.FlexWrap.WRAP);
                buttonLayout.setWidthFull();
                buttonLayout.setAlignItems(Alignment.CENTER); // Выравнивание по вертикали
                buttonLayout.setJustifyContentMode(JustifyContentMode.START); // Выравнивание по горизонтали

                for (AvailableResourceResponse.ScheduleBySlot scheduleBySlot : daySchedule.getScheduleBySlot()) {
                    for (AvailableResourceResponse.Slot slot : scheduleBySlot.getSlot()) {
                        ZonedDateTime zdt = slot.getStartTime();
                        LocalDateTime ldt = zdt.toLocalDateTime().plusHours(3);
                        String timeString = ldt.format(timeFormatter);

                        Button timeButton = new Button(timeString, event -> {
                            transferService.setSelectedTime(ldt);
                            Notification.show("Выбрано время: " + timeString);
                            DateTimeFormatter formatter = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
                            CreateAppointmentDto caDto = new CreateAppointmentDto();
                            if (!transferService.isShifting()) {
                                InquiryPurposeDto ipDto = newRecord.getInquiryPurpose();
                                caDto.setOmsNumber(transferService.getPolice().getOmsNumber());
                                caDto.setBirthDate(transferService.getPolice().getBirthDate());
                                caDto.setAvailableResourceId(freeTime.getPayload().getAvailableResource().getId());
                                caDto.setComplexResourceId(scheduleBySlot.getComplexResourceId());
                                caDto.setStartTime(slot.getStartTime().withZoneSameInstant(ZoneId.of("Europe/Moscow")).format(formatter));
                                caDto.setEndTime(slot.getEndTime().withZoneSameInstant(ZoneId.of("Europe/Moscow")).format(formatter));
                                caDto.setReceptionTypeId(freeTime.getPayload().getAvailableResource().getReceptionType().get(0).getCode());
                                caDto.setInquiryPurposeCode(ipDto.getInquiryPurposeCode());
                                caDto.setInquiryPurposeId(ipDto.getInquiryPurposeId());
                            } else {
                                caDto.setOmsNumber(transferService.getPolice().getOmsNumber());
                                caDto.setBirthDate(transferService.getPolice().getBirthDate());
                                caDto.setAvailableResourceId(freeTime.getPayload().getAvailableResource().getId());
                                caDto.setComplexResourceId(scheduleBySlot.getComplexResourceId());
                                caDto.setStartTime(slot.getStartTime().withZoneSameInstant(ZoneId.of("Europe/Moscow")).format(formatter));
                                caDto.setEndTime(slot.getEndTime().withZoneSameInstant(ZoneId.of("Europe/Moscow")).format(formatter));
                                caDto.setAppointmentId(transferService.getRecordDto().getAppointmentId());
                            }
                            ResponseEntity<AppointmentResponse> apr = newRecord.recording(caDto);
                            if (apr==null) {
                                Notification.show("NULL!!! ((((");
                                Notification.show(caDto.toString());
                            }
                            if (apr.getStatusCode() == HttpStatus.OK) {
                                Notification.show("SUCCESS!");
                            } else {
                                Notification.show(apr.getStatusCode() + " " + apr.getBody());
                            }
                            UI.getCurrent().navigate(Actions.class);

                        });


                        // Добавляем отступы между кнопками
                        timeButton.getStyle().set("margin", "5px");
                        buttonLayout.add(timeButton);
                    }
                }
                add(buttonLayout);
            }
        } else {
            Notification.show("Не выбраны врач или полис", 3000, Notification.Position.MIDDLE);
            add(new Button("Назад", e -> UI.getCurrent().navigate("Назад")));
        }
    }
}