package ru.formatc.emiasapp.frames;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;


import org.springframework.beans.factory.annotation.Value;
import ru.formatc.emiasapp.model.polices.Police;
import ru.formatc.emiasapp.model.polices.PoliceDto;
import ru.formatc.emiasapp.service.DataTransferService;
import ru.formatc.emiasapp.service.PolicesInfo;


import java.util.List;

@Route("")
@PageTitle("Моя форма")
public class MainFrame extends VerticalLayout {
    private final PolicesInfo policesInfo;
    private final DataTransferService transferService;

    public MainFrame(PolicesInfo policesInfo,
                     DataTransferService transferService) {
        this.policesInfo = policesInfo;
        this.transferService = transferService;
        initUI();
    }

    private void initUI() {
        ComboBox<PoliceDto> comboBox = new ComboBox<>("Выберите полис...");
        comboBox.setItemLabelGenerator(PoliceDto::getPoliceName);
        try {
            List<PoliceDto> policesList = policesInfo.getPoliciesList();
            comboBox.setItems(policesList);
            Notification.show("Загружено " + policesList.size() + " полисов");
        } catch (Exception ex) {
            Notification.show("Ошибка загрузки: " + ex.getMessage(), 5000,
                    Notification.Position.MIDDLE);
        }

        comboBox.addValueChangeListener(e -> {
            if (e.getValue() != null) {
                Notification.show("Выбран полис: " + e.getValue().toString());
            }
        });

        Button submitButton = new Button("Выбрать",
                event -> {
                    if (comboBox.getValue() != null) {
                        PoliceDto policeDto = comboBox.getValue();
                        transferService.setPoliceHolderName(policeDto.getPoliceName());
                        Police police = new Police(policeDto.getOmsNumber(), policeDto.getBirthDate());
                        transferService.updateTokens();
                        transferService.setPolice(police);
                        transferService.setPermissionType(policeDto.getPermissionType());
                        UI.getCurrent().navigate(Actions.class);
                    } else {
                        Notification.show("Полис не выбран!");
                    }

                });
        add(comboBox, submitButton);
    }
}