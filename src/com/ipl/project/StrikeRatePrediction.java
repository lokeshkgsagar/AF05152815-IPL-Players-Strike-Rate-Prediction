package com.ipl.project;

import java.sql.*;
import java.util.Scanner;

public class StrikeRatePrediction {

    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            if (con == null) {
                System.out.println("Connection failed");
                return;
            }

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter player name: ");
            String pname = sc.nextLine();

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM players WHERE name = ?"
            );
            ps.setString(1, pname);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String name = rs.getString("name");
                int runs = rs.getInt("runs");
                int balls = rs.getInt("balls");
                int matches = rs.getInt("matches");

                double strikeRate = ((double) runs / balls) * 100;
                double predictedSR = strikeRate + (matches * 0.01);

                System.out.println("Player: " + name);
                System.out.println("Actual SR: " + strikeRate);
                System.out.println("Predicted SR: " + predictedSR);
            } 
            else {
                System.out.println("Player not found ❌");
            }

            con.close();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}