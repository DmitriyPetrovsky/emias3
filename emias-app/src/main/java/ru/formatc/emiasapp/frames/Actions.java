package ru.formatc.emiasapp.frames;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.menubar.MenuBar;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import ru.formatc.emiasapp.service.DataTransferService;

@Route("/actions")
@PageTitle("Моя форма")
public class Actions extends VerticalLayout {
    private final DataTransferService transferService;

    public Actions(DataTransferService transferService) {
        this.transferService = transferService;
        if (transferService.getPolice() != null) {
            MenuBar menuBar = new MenuBar();
            menuBar.addItem("Получить информацию о записях", event -> {
                UI.getCurrent().navigate(ActiveRecords.class);
            });
            menuBar.addItem("Записаться к врачу", event -> {
                UI.getCurrent().navigate(Specs.class);
            });
            menuBar.addItem("Ловец талонов", event -> {
                UI.getCurrent().navigate(Catcher.class);
            });
            H3 pol = new H3("Выбран полис: " + transferService.getPoliceHolderName());
            add(menuBar, pol);
        } else {
            H3 header = new H3("Вы забыли выбрать полис!");
            add(header);
        }
        Button toMainFrame = new Button("К выбору полиса", event -> {
            UI.getCurrent().navigate(MainFrame.class);});
        add(toMainFrame);
    }

}
