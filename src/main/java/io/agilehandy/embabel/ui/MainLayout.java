package io.agilehandy.embabel.ui;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.splitlayout.SplitLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import io.agilehandy.embabel.agent.AgentService;
import io.agilehandy.embabel.agent.Customer;
import io.agilehandy.embabel.agent.CustomerRepository;
import io.netty.util.internal.StringUtil;

@PageTitle("Home Repair Portal")
@Route(value = "")
public class MainLayout extends SplitLayout {

    private final CustomerRepository repository;
    private final AgentService agentService;

    Grid<Customer> grid;
    TextField filterText = new TextField();
    IssueForm form;

    public MainLayout(CustomerRepository repository, AgentService agentService) {
        this.repository = repository;
        this.agentService = agentService;

        var main = new VerticalLayout();
        main.add(this.getHeader());
        main.add(this.getToolbar());
        main.add(this.getGrid());

        setSizeFull();
        setSplitterPosition(70);
        addToPrimary(main);
        addToSecondary(this.getSideBar());

        closeEditor();
    }

    private Component getGrid() {
        grid = new Grid<>(Customer.class);
        grid.setColumns("name", "address", "email", "phone");
        grid.setItems(repository.findAll());
        grid.getColumns().forEach(col -> col.setAutoWidth(true));
        grid.asSingleSelect().addValueChangeListener(event ->
                editCustomer(event.getValue()));
        return grid;
    }

    private Component getHeader() {
        var header = new HorizontalLayout();
        Image img = new Image("images/home_repair.jpeg", "Home Repair");
        img.setWidth("100px");
        header.add(img);
        header.add(new H2("Intelligent Home Repair Service"));
        header.setVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
        header.getStyle().set("text-align", "center");
        return header;
    }

    private Component getSideBar() {
        var side = new VerticalLayout();

        //form
        form = new IssueForm();
        form.setWidth("25em");
        //handle events fired by buttons on the form
        form.addListener(IssueForm.SaveEvent.class, this::saveCustomer);
        form.addListener(IssueForm.DeleteEvent.class, this::deleteCustomer);
        form.addListener(IssueForm.CloseEvent.class, e -> closeEditor());

        side.add(form);
        return side;
    }

    private void saveCustomer(IssueForm.SaveEvent event) {
        repository.add(event.getCustomer());
        updateList();
        closeEditor();
    }

    private void deleteCustomer(IssueForm.DeleteEvent event) {
        repository.delete(event.getCustomer());
        updateList();
        closeEditor();
    }

    private void updateList() {
        if(StringUtil.isNullOrEmpty(filterText.getValue())) {
            grid.setItems(repository.findAll());
        } else {
            grid.setItems(repository.findByLikeName(filterText.getValue()));
        }
    }

    private HorizontalLayout getToolbar() {
        filterText.setPlaceholder("Filter by name...");
        filterText.setClearButtonVisible(true);
        filterText.setValueChangeMode(ValueChangeMode.LAZY);
        filterText.addValueChangeListener(e -> updateList());

        Button addCustomerButton = new Button("Add Customer");
        addCustomerButton.addClickListener(click -> addCustomer());

        HorizontalLayout toolbar = new HorizontalLayout(filterText, addCustomerButton);
        toolbar.addClassName("toolbar");
        return toolbar;
    }

    public void editCustomer(Customer customer) {
        if (customer == null) {
            closeEditor();
        } else {
            form.setCustomer(customer);
            form.setVisible(true);
            addClassName("editing");
        }
    }

    private void closeEditor() {
        form.setCustomer(null);
        form.setVisible(false);
        removeClassName("editing");
    }

    private void addCustomer() {
        grid.asSingleSelect().clear();
        editCustomer(new Customer(null, null, null, null, null));
    }

}
