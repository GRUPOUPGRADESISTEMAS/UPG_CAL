package com.example.calculator.ui;

import java.math.BigDecimal;

import com.example.calculator.service.CalculatorService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.FlexLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route("")
@PageTitle("Calculator")
public class CalculatorView extends VerticalLayout {
    private final CalculatorService calculatorService;

    private String current = "";
    private BigDecimal primaryValue = null;
    private String pendingOperation = null;

    private Div display;

    public CalculatorView(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;

        setSizeFull();
        setAlignItems(Alignment.CENTER);

        setJustifyContentMode(JustifyContentMode.START);

        // Estilos
        display = new Div();
        display.setText("0");
        display.getStyle()
                .set("font-size", "48px")
                .set("width", "300px")
                .set("text-align", "right")
                .set("padding", "20px")
                .set("border", "1px solid #000000");

        add(display);

        FlexLayout grid = new FlexLayout();

        grid.setFlexWrap(FlexLayout.FlexWrap.WRAP);

        grid.setWidth("300px");

        String[] buttons = {
                "%", "CE", "C", "⌫",
                "1/x", "^", "2√x", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "", "0", ".", "="
        };

        for (String b : buttons) {
            Button btn = new Button(b);
            btn.setWidth("75px");
            btn.setHeight("75px");
            btn.getStyle()
                    .set("font-size", "20px");

            btn.addClickListener(event -> handleClick(b));

            grid.add(btn);
        }

        add(grid);
    }

    private void handleClick(String keyboard) {
        try {
            if (keyboard.matches("[0-9]")) {
                current += keyboard;
                updateDisplay(current);
                return;
            }

            if (keyboard.equals(".")) {
                if (!current.contains(".")) {
                    current += ".";
                    updateDisplay(current);
                }
                return;
            }

            if (keyboard.equals("C") || keyboard.equals("CE")) {
                clear();
                return;
            }

            if (keyboard.equals("=")) {
                IO.println("ANTES DE LA OPERACION");
                calculate();
                IO.println("DESPUES DE LA OPERACION");
                return;
            }

            // Operaciones Básicas
            switch (keyboard) {
                case "+":
                    operation("add");
                    break;
                case "-":
                    operation("sub");
                    break;
                case "*":
                    operation("mul");
                    break;
                case "/":
                    operation("div");
                    break;
                case "^":
                    operation("pow");
                    break;
                case "2√x":
                    operation("sqrt");
                    calculate();
                    break;
            }
            IO.println("Button pressed: " + keyboard);
        } catch (Exception ex) {
            IO.println("ERROR: " + ex.getMessage());
            updateDisplay("error");
        }
    }

    private void operation(String op) {
        if (!current.isEmpty()) {
            primaryValue = new BigDecimal(current);
            pendingOperation = op;
            current = "";
        }
    }

    private void calculate() {
        if (!current.isEmpty() && pendingOperation != null && primaryValue != null) {
            BigDecimal a = primaryValue;
            BigDecimal b = new BigDecimal(current);

            BigDecimal result = null;

            IO.println("OPERACION: " + pendingOperation);

            switch (pendingOperation) {
                case "add":
                    result = calculatorService.Add(a, b);
                    break;
                case "sub":
                    result = calculatorService.Sub(a, b);
                    break;
                case "mul":
                    result = calculatorService.Mul(a, b);
                    break;
                case "div":
                    result = calculatorService.Div(a, b);
                    break;
                case "pow":
                    result = calculatorService.Power(a, b);
                    break;
                case "sqrt":
                    result = calculatorService.Sqrt(a);
                default:
                    throw new IllegalArgumentException("Operacion no permitida");

            }

            updateDisplay(result.stripTrailingZeros().toPlainString());
            primaryValue = null;
            pendingOperation = null;
            current = display.getText();
        }
    }

    private void updateDisplay(String text) {
        display.setText(text);
    }

    private void clear() {
        current = "";
        primaryValue = null;
        pendingOperation = null;
        updateDisplay("0");
    }
}
