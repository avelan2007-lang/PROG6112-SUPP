package com.mycompany.icalculation;

import javax.swing.*;
import java.awt.event.*;
import java.io.*;

public class GardenForm extends JFrame {
    
    private JTextField txtName, txtPrice;
    private JRadioButton radLeaf, radLawn, radHedge;
    private ButtonGroup group;
    private JTextArea txtOutput;

    public GardenForm() {
        setTitle("Garden Service");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 
        setLayout(null); 

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0)); 
        fileMenu.add(exitItem);
        
        JMenu toolsMenu = new JMenu("Tools");
        JMenuItem processItem = new JMenuItem("Process");
        JMenuItem clearItem = new JMenuItem("Clear");
        toolsMenu.add(processItem);
        toolsMenu.add(clearItem);
        menuBar.add(fileMenu);
        menuBar.add(toolsMenu);
        setJMenuBar(menuBar);

        JLabel lblName = new JLabel("Customer Name:");
        lblName.setBounds(30, 30, 120, 25);
        add(lblName);
        txtName = new JTextField();
        txtName.setBounds(160, 30, 200, 25);
        add(txtName);

        JLabel lblService = new JLabel("Garden Services:");
        lblService.setBounds(30, 70, 120, 25);
        add(lblService);
        
        radLeaf = new JRadioButton("Leaf Clearance");
        radLeaf.setBounds(160, 70, 150, 25);
        radLawn = new JRadioButton("Lawn Moving");
        radLawn.setBounds(160, 95, 150, 25);
        radHedge = new JRadioButton("Hedge Cutting");
        radHedge.setBounds(160, 120, 150, 25);
        
        group = new ButtonGroup();
        group.add(radLeaf); group.add(radLawn); group.add(radHedge);
        add(radLeaf); add(radLawn); add(radHedge);

        JLabel lblPrice = new JLabel("Price:");
        lblPrice.setBounds(30, 160, 120, 25);
        add(lblPrice);
        txtPrice = new JTextField();
        txtPrice.setBounds(160, 160, 200, 25);
        add(txtPrice);

        JButton btnProcess = new JButton("PROCESS");
        btnProcess.setBounds(160, 200, 100, 30);
        add(btnProcess);

        txtOutput = new JTextArea();
        txtOutput.setBounds(30, 250, 380, 130);
        txtOutput.setEditable(false);
        add(txtOutput);

        btnProcess.addActionListener(e -> processSale());
        processItem.addActionListener(e -> processSale());
        
        clearItem.addActionListener(e -> {
            txtName.setText("");
            txtPrice.setText("");
            txtOutput.setText("");
            group.clearSelection(); 
        });
    }

    private void processSale() {
        try {
            String name = txtName.getText();
            double price = Double.parseDouble(txtPrice.getText());
            
            String service = "";
            if (radLeaf.isSelected()) service = "Leaf Clearance";
            else if (radLawn.isSelected()) service = "Lawn Moving";
            else if (radHedge.isSelected()) service = "Hedge Cutting";
            else {
                JOptionPane.showMessageDialog(this, "Select a service.");
                return;
            }

            Calculation calc = new Calculation(price);
            double vat = calc.GetVat();
            double discount = calc.GetDiscount();
            double total = calc.GetTotal();

            String msg = "Customer Name: " + name + "\n" +
                         "GARDEN SERVICE: " + service + "\n" +
                         "VAT: R " + vat + "\n" +
                         "DISCOUNT: R " + discount + "\n" +
                         "TOTAL: R " + total;
            JOptionPane.showMessageDialog(this, msg, "Message", JOptionPane.INFORMATION_MESSAGE);
            txtOutput.setText(msg);

            PrintWriter pw = new PrintWriter(new FileWriter("data.txt", true));
            pw.println("DATA LOG");
            pw.println("****************************");
            pw.println("Customer Name: " + name);
            pw.println("GARDEN SERVICE: " + service);
            pw.println("VAT: R " + vat);
            pw.println("DISCOUNT: R " + discount);
            pw.println("TOTAL: R " + total);
            pw.println("****************************");
            pw.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter valid number for price.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GardenForm().setVisible(true));
    }
}
