package ru.formatc.emiasapp.frames;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.html.Hr;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import ru.formatc.emiasapp.model.newRecord.SpecialityDto;
import ru.formatc.emiasapp.model.polices.PoliceForRecord;
import ru.formatc.emiasapp.service.DataTransferService;
import ru.formatc.emiasapp.service.NewRecord;


import java.util.List;

@Route("/specs")
@PageTitle("Выбор специалиста")
public class Specs extends VerticalLayout {
    private final DataTransferService transferService;
    private final NewRecord newRecord;

    public Specs(DataTransferService transferService, NewRecord newRecord) {
        this.transferService = transferService;
        this.newRecord = newRecord;

        if (transferService.getPolice() != null) {
            H3 h5 = new H3("Выберите специальность:");
            Hr hr1 = new Hr();
            add(h5, hr1);
            List<SpecialityDto> specs = newRecord.getSpecialities();
            specs.forEach(spec -> {
                Button button = new Button(spec.getSpecialityName(), e -> {
                    PoliceForRecord pfr = new PoliceForRecord(transferService.getPolice(), spec.getCode());
                    transferService.setDoctorList(newRecord.getDoctorsList(pfr));
                    transferService.setSpecialityCode(spec.getCode());
                    Notification.show("Выбрана: " + spec.getSpecialityName());
                    UI.getCurrent().navigate(DoctorChoice.class);
                });
                add(button);
            });
        } else {
            H3 header = new H3("Вы забыли выбрать полис!");
            add(header);
        }
        Hr hr2 = new Hr();
        Button toMenuPage = new Button("К меню", event -> {
            UI.getCurrent().navigate(Actions.class);});
        Button toMainFrame = new Button("К выбору полиса", event -> {
            UI.getCurrent().navigate(MainFrame.class);});
        add(hr2, toMenuPage, toMainFrame);

    }

}
