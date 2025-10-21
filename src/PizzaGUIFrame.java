import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class PizzaGUIFrame extends JFrame implements ActionListener {
    JPanel crustPanel, sizePanel, toppingsPanel, outputPanel, buttonPanel;
    JButton orderButton, clearButton, quitButton;
    JRadioButton thinCrustButton = new JRadioButton("Thin Crust");
    JRadioButton regularCrustButton = new JRadioButton("Regular Crust");
    JRadioButton deepDishCrustButton = new JRadioButton("Deep-dish Crust");
    JComboBox<String> comboBox = new JComboBox<>(new String[]{"Small", "Medium", "Large", "Super"});
    JCheckBox pepperoniBox = new JCheckBox("Pepperoni");
    JCheckBox mushroomsBox = new JCheckBox("Mushrooms");
    JCheckBox onionsBox = new JCheckBox("Onions");
    JCheckBox baconBox = new JCheckBox("Bacon");
    JCheckBox sausageBox = new JCheckBox("Sausage");
    JCheckBox olivesBox = new JCheckBox("Olives");
    JTextArea textArea = new JTextArea();
    double orderTotal = 0;
    double basePrice = 0;
    String crust;
    String size;
    final double TAX_RATE = .07;
    ArrayList<String> selectedToppings = new ArrayList<>();
    public PizzaGUIFrame() {
        super("Pizza GUI");
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        setSize(600, 600);

        crustPanel = new JPanel();
        crustPanel.add(thinCrustButton);
        crustPanel.add(regularCrustButton);
        crustPanel.add(deepDishCrustButton);


        sizePanel = new JPanel();
        sizePanel.add(comboBox);

        toppingsPanel = new JPanel();
        toppingsPanel.add(pepperoniBox);
        toppingsPanel.add(mushroomsBox);
        toppingsPanel.add(onionsBox);
        toppingsPanel.add(baconBox);
        toppingsPanel.add(sausageBox);
        toppingsPanel.add(olivesBox);

        outputPanel = new JPanel();
        textArea.setEditable(false);
        textArea.setRows(10);
        textArea.setColumns(40);
        outputPanel.add(new JScrollPane(textArea));

        buttonPanel = new JPanel();
        orderButton = new JButton("Order");
        clearButton = new JButton("Clear");
        quitButton = new JButton("Quit");
        buttonPanel.add(orderButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(quitButton);

        add(crustPanel);
        add(sizePanel);
        add(toppingsPanel);
        add(outputPanel);
        add(buttonPanel);
        setVisible(true);

        orderButton.addActionListener(this);
        clearButton.addActionListener(this);
        quitButton.addActionListener(this);
    }
    @Override
    public void actionPerformed(ActionEvent e){
        Object source = e.getSource();
        if(source == orderButton){
            orderTotal = 0;
            selectedToppings.clear();
            textArea.setText("");
            if(thinCrustButton.isSelected()){
                crust =  "Thin Crust";
            }
            else if(regularCrustButton.isSelected()){
                crust =  "Regular Crust";
            }
            else if(deepDishCrustButton.isSelected()){
                crust =  "Deep-dish Crust";
            }
            int index = comboBox.getSelectedIndex();
            switch(index){
                case 0:
                    size = "Small";
                    orderTotal+=8;
                    basePrice = 8;
                    break;
                case 1:
                    size = "Medium";
                    orderTotal+=12;
                    basePrice = 12;
                    break;
                case 2:
                    size = "Large";
                    orderTotal+=16;
                    basePrice = 16;
                    break;
                case 3:
                    size = "Super";
                    orderTotal+=20;
                    basePrice = 20;
                    break;
            }
            if(pepperoniBox.isSelected()){
                selectedToppings.add("Pepperoni");
                orderTotal += 1;
            }
            if(mushroomsBox.isSelected()){
                selectedToppings.add("Mushrooms");
                orderTotal += 1;
            }
            if(baconBox.isSelected()){
                selectedToppings.add("Bacon");
                orderTotal += 1;
            }
            if(olivesBox.isSelected()){
                selectedToppings.add("Olives");
                orderTotal += 1;
            }
            if(onionsBox.isSelected()){
                selectedToppings.add("Onions");
                orderTotal += 1;
            }
            if(sausageBox.isSelected()){
                selectedToppings.add("Sausage");
                orderTotal += 1;
            }
            textArea.setText("");
            textArea.append("=========================================\n");
            textArea.append(crust + " (" + size + ")\t$" + String.format("%.2f", basePrice) + "\n");
            textArea.append("Toppings:" + selectedToppings.toString() + "\n");
            textArea.append("\n Subtotal: " + orderTotal);
            textArea.append("\n Tax: " + (orderTotal * TAX_RATE));
            textArea.append("\n-------------------------------------------------------------------------\n");
            textArea.append("Total: " + (orderTotal + (orderTotal * TAX_RATE)));

        }
        else if(source == clearButton){
            textArea.setText("");
            selectedToppings.clear();
            orderTotal = 0;
            basePrice = 0;
            pepperoniBox.setSelected(false);
            mushroomsBox.setSelected(false);
            baconBox.setSelected(false);
            sausageBox.setSelected(false);
            olivesBox.setSelected(false);
            onionsBox.setSelected(false);
            thinCrustButton.setSelected(false);
            regularCrustButton.setSelected(false);
            deepDishCrustButton.setSelected(false);
        }
        else if(source == quitButton){
            System.exit(0);
        }
    }
}
