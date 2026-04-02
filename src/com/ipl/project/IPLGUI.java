package com.ipl.project;

import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class IPLGUI {

    public static void main(String[] args) {

        // Frame
        JFrame frame = new JFrame("IPL Strike Rate Predictor");
        frame.setSize(400, 300);
        frame.setLayout(null);

        // Label
        JLabel label = new JLabel("Enter Player Name:");
        label.setBounds(30, 30, 150, 30);
        frame.add(label);

        // Text Field
        JTextField textField = new JTextField();
        textField.setBounds(180, 30, 150, 30);
        frame.add(textField);

        // Button
        JButton button = new JButton("Search");
        button.setBounds(120, 80, 120, 30);
        frame.add(button);

        // Output Area
        JTextArea output = new JTextArea();
        output.setBounds(30, 130, 320, 100);
        frame.add(output);

        // Button Action
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String pname = textField.getText();

                try {
                    Connection con = DBConnection.getConnection();

                    PreparedStatement ps = con.prepareStatement(
                        "SELECT * FROM players WHERE name = ?"
                    );
                    ps.setString(1, pname);

                    ResultSet rs = ps.executeQuery();

                    if (rs.next()) {
                        int runs = rs.getInt("runs");
                        int balls = rs.getInt("balls");
                        int matches = rs.getInt("matches");

                        double strikeRate = ((double) runs / balls) * 100;
                        double predictedSR = strikeRate + (matches * 0.01);

                        output.setText(
                            "Player: " + pname +
                            "\nActual SR: " + strikeRate +
                            "\nPredicted SR: " + predictedSR
                        );
                    } else {
                        output.setText("Player not found ❌");
                    }

                    con.close();

                } catch (Exception ex) {
                    output.setText("Error: " + ex);
                }
            }
        });

        frame.setVisible(true);
    }
}