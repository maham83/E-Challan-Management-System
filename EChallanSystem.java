/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.echallan.system;

/**
 *
 * @author hp
 */
import javax.swing.*;
import java.awt.event.*;

class Driver {
    private String name;
    private String license;
    
    public Driver(String name, String license) {
        this.name = name;
        this.license = license;
    }
    
    public String getName() {
        return name;
    }

    public String getLicense() {
        return license;
    }
}

class Challan {
    protected Driver driver;

    public Challan(Driver driver) {
        this.driver = driver;
    }

    int fine() {
        return 0;
    }
}

class OverSpeeding extends Challan {
    public OverSpeeding(Driver d) {
        super(d);
    }

    int fine() {
        return 2000;
    }
}

class SignalBreak extends Challan {
    public SignalBreak(Driver d) {
        super(d);
    }

    int fine() {
        return 1500;
    }
}

class NoHelmet extends Challan {
    public NoHelmet(Driver d) {
        super(d);
    }

    int fine() {
        return 1000;
    }
}

class WrongParking extends Challan {
    public WrongParking(Driver d) {
        super(d);
    }

    int fine() {
        return 500;
    }
}

// GUI
public class EChallanSystem extends JFrame implements ActionListener {

    JTextField nameField, licenseField;
    JButton overBtn, signalBtn, helmetBtn, parkingBtn, clearBtn;
    JTextArea result;

    public EChallanSystem() {

        setTitle("E-Challan Management System");
        setSize(500, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        add(panel);

        JLabel title = new JLabel("E-CHALLAN SYSTEM");
        title.setBounds(160, 20, 200, 25);
        panel.add(title);

        JLabel nameLabel = new JLabel("Driver Name:");
        nameLabel.setBounds(30, 60, 100, 25);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(140, 60, 250, 25);
        panel.add(nameField);

        JLabel licenseLabel = new JLabel("License No:");
        licenseLabel.setBounds(30, 100, 100, 25);
        panel.add(licenseLabel);

        licenseField = new JTextField();
        licenseField.setBounds(140, 100, 250, 25);
        panel.add(licenseField);

        overBtn = new JButton("OverSpeeding");
        signalBtn = new JButton("Signal Break");
        helmetBtn = new JButton("No Helmet");
        parkingBtn = new JButton("Wrong Parking");
        clearBtn = new JButton("Clear");

        overBtn.setBounds(30, 150, 120, 30);
        signalBtn.setBounds(160, 150, 120, 30);
        helmetBtn.setBounds(290, 150, 120, 30);
        parkingBtn.setBounds(95, 190, 130, 30);
        clearBtn.setBounds(245, 190, 100, 30);

        panel.add(overBtn);
        panel.add(signalBtn);
        panel.add(helmetBtn);
        panel.add(parkingBtn);
        panel.add(clearBtn);

        result = new JTextArea();
        result.setBounds(30, 240, 400, 100);
        result.setEditable(false);
        panel.add(result);

        overBtn.addActionListener(this);
        signalBtn.addActionListener(this);
        helmetBtn.addActionListener(this);
        parkingBtn.addActionListener(this);
        clearBtn.addActionListener(this);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == clearBtn) {
            nameField.setText("");
            licenseField.setText("");
            result.setText("");
            return;
        }

        Driver d = new Driver(nameField.getText(), licenseField.getText());

        Challan c;
        String type = "";

        if (e.getSource() == overBtn) {
            c = new OverSpeeding(d);
            type = "OverSpeeding";
        } else if (e.getSource() == signalBtn) {
            c = new SignalBreak(d);
            type = "Signal Break";
        } else if (e.getSource() == helmetBtn) {
            c = new NoHelmet(d);
            type = "No Helmet";
        } else {
            c = new WrongParking(d);
            type = "Wrong Parking";
        }

        result.setText(
            "Driver Name : " + d.getName() +
             "\nLicense No  : " + d.getLicense() +
              "\nViolation   : " + type +
              "\nFine Amount : Rs. " + c.fine()
        );
    }

    public static void main(String[] args) {
        new EChallanSystem();
    }
}