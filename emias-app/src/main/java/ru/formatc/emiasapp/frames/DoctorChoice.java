package ru.formatc.emiasapp.frames;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.H5;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import ru.formatc.emiasapp.model.doctorsInfo.Doctor;
import ru.formatc.emiasapp.service.DataTransferService;

import java.util.List;

@Route("/doctorchoice")
@PageTitle("Выбор специалиста")
public class DoctorChoice extends VerticalLayout {
    private final DataTransferService transferService;

    public DoctorChoice(DataTransferService transferService) {
        this.transferService = transferService;

        if (transferService.getPolice() != null) {
            List<Doctor> doctorList = transferService.getDoctorList();
            if (doctorList != null) {
                H3 title = new H3("Выберите доктора:");
                Hr hr1 = new Hr();
                add(title, hr1);
                doctorList.forEach(doc -> {
                    Button button = new Button(doc.getFullName(), e -> {
                        transferService.setDoctor(doc);
                        transferService.setShifting(false);
                        Notification.show("Выбран: " + doc.getFullName());
                        UI.getCurrent().navigate(TimeSelect.class);
                    });
                    H5 nearerRecord = new H5("Ближайшая запись: " + doc.getTime());
                    H5 address = new H5("Адрес: " + doc.getAddress());
                    add(button, nearerRecord, address);
                });
            } else {
                H5 empty = new H5("Свободных таллонов нет");
                add(empty);
            }

        } else {
            H3 header = new H3("Вы забыли выбрать полис!");
            add(header);
        }
        Hr hr = new Hr();
        Button toMenuPage = new Button("К меню", event -> {
            UI.getCurrent().navigate(Actions.class);});
        Button toMainFrame = new Button("К выбору полиса", event -> {
            UI.getCurrent().navigate(MainFrame.class);});
        add(hr, toMenuPage, toMainFrame);
    }
}
