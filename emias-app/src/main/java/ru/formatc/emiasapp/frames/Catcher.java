package ru.formatc.emiasapp.frames;

import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.datetimepicker.DateTimePicker;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import ru.formatc.emiasapp.model.CatcherSetDto;
import ru.formatc.emiasapp.model.doctorsInfo.Doctor;
import ru.formatc.emiasapp.model.newRecord.SpecialityDto;
import ru.formatc.emiasapp.service.DataTransferService;
import ru.formatc.emiasapp.service.NewRecord;


import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

@Route("/catcher")
@PageTitle("Уловитель талонов")
public class Catcher extends VerticalLayout {
    private final NewRecord newRecord;
    private final DataTransferService transferService;

    private CatcherSetDto catcherSetDto;

    public Catcher(NewRecord newRecord, DataTransferService transferService) {
        this.newRecord = newRecord;
        this.transferService = transferService;
        catcherSetDto = new CatcherSetDto();

        ComboBox<SpecialityDto> comboBox = new ComboBox<>("Выберите специальность");
        comboBox.setItemLabelGenerator(SpecialityDto::getSpecialityName);
        try {
            List<SpecialityDto> specList = newRecord.getSpecialities();
            comboBox.setItems(specList);
        } catch (Exception ex) {
            Notification.show("Ошибка загрузки: " + ex.getMessage(), 5000,
                    Notification.Position.MIDDLE);
        }

        ComboBox<Doctor> comboBox1 = new ComboBox<>("Выберите доктора");
        comboBox1.setItemLabelGenerator(Doctor::getFullName);
        try {
            if (catcherSetDto.getSpecialityDto() != null) {
                List<Doctor> docList = newRecord.getAllDoctorsList(catcherSetDto.getSpecialityDto().getCode());
                comboBox1.setItems(docList);
            }


        } catch (Exception ex) {
            Notification.show("Ошибка загрузки: " + ex.getMessage(), 5000,
                    Notification.Position.MIDDLE);
        }


        comboBox.addValueChangeListener(e -> {
            if (e.getValue() != null) {
                catcherSetDto.setSpecialityDto(e.getValue());
                comboBox1.setItemLabelGenerator(doctor -> {
                    if (doctor.getTime() != null) {
                        return doctor.getFullName();
                    } else {
                        return "НЕДОСТУПНО " + doctor.getFullName();
                    }
                });

                try {
                    List<Doctor> docList = newRecord.getAllDoctorsList(catcherSetDto.getSpecialityDto().getCode());
                    comboBox1.setItems(docList);
                } catch (Exception ex) {
                    Notification.show("Ошибка загрузки: " + ex.getMessage(), 5000,
                            Notification.Position.MIDDLE);
                }
                Notification.show("Выбрана специальность: " + e.getValue().toString());
            }
        });
        HorizontalLayout dates = new HorizontalLayout();
        DateTimePicker startTime = new DateTimePicker("Время начала");
        startTime.setLocale(new Locale("ru", "RU"));
        DateTimePicker endTime = new DateTimePicker("Время окончания");
        dates.add(startTime, endTime);
        add(comboBox, comboBox1, dates);
    }
}