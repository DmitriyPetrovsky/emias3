package ru.formatc.emiasapp.frames;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H5;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import ru.formatc.emiasapp.model.polices.PoliceForGetShedule;
import ru.formatc.emiasapp.model.polices.PoliceForRenew;
import ru.formatc.emiasapp.model.records.RecordDto;
import ru.formatc.emiasapp.service.DataTransferService;
import ru.formatc.emiasapp.service.NewRecord;
import ru.formatc.emiasapp.service.Records;


import java.util.List;

@Route("/activerecords")
@PageTitle("Активные записи")
public class ActiveRecords extends VerticalLayout {

    private final DataTransferService transferService;
    private final Records records;
    private final NewRecord newRecord;

    public ActiveRecords(DataTransferService transferService, Records records, NewRecord newRecord) {
        this.transferService = transferService;
        this.records = records;
        this.newRecord = newRecord;

        if (transferService.getPolice() != null) {
            List<RecordDto> listOfRecords = records.getRecords();
            H3 quantity = new H3("Всего активных записей: " + listOfRecords.size());
            Hr hrr = new Hr();
            add(quantity, hrr);
            if (listOfRecords.size() > 0) {
                for (RecordDto record : listOfRecords) {
                    HorizontalLayout horizontalLayout = new HorizontalLayout();
                    Button button1 = new Button("Перенести запись",
                            event -> {
                        PoliceForRenew pol = new PoliceForRenew(transferService.getPolice(), String.valueOf(record.getAppointmentId()));
                        transferService.setAppointmentId(record.getAppointmentId());
                        transferService.setRecordDto(record);
                        transferService.setDoctorList(newRecord.getDoctorsList(pol));
                                UI.getCurrent().navigate(DoctorRenew.class);
                    });
                    Button button2 = new Button("Отменить запись", event -> {
                        PoliceForGetShedule police = new PoliceForGetShedule(transferService.getPolice(), record.getAppointmentId());
                        newRecord.cancel(police);
                        UI.getCurrent().getPage().reload();
                    });
                    String[] timeArr =  record.getStartTime().split("T");
                    H5 docType = new H5(record.getSpecialityName() != null ? record.getSpecialityName() : record.getLdpTypeName());
                    H5 docName = new H5(record.getDoctorFio() != null ? "ФИО: " + record.getDoctorFio() : "");
                    H5 time = new H5("Время приёма: " + timeArr[1].substring(0, 5) + " " + timeArr[0]);
                    H5 address = new H5("Адрес: " + record.getAddress());
                    Hr hr = new Hr();
                    horizontalLayout.add(button1, button2);
                    add(horizontalLayout, docType, docName, time, address, hr);
                }
            }
        } else {
            H1 header = new H1("Вы забыли выбрать полис!");
            add(header);
        }
        Button toMenuPage = new Button("К меню", event -> {
            UI.getCurrent().navigate(Actions.class);});
        add(toMenuPage);
        Button toMainFrame = new Button("К выбору полиса", event -> {
            UI.getCurrent().navigate(MainFrame.class);});
        add(toMainFrame);

    }

}

