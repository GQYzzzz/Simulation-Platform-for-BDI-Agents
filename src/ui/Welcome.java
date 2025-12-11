/*
 *     furp-23-smr
 *     Copyright (C) 2023  Bokai Zhang, Guanghao Xu, Qianyun Gong, Yifan Yu, Zhongyang Hua
 *     University of Nottingham Ningbo China
 *     Email: ssybz2@nottingham.edu.cn (Bokai Zhang)
 *
 *     This program is free software: you can redistribute it and/or modify
 *     it under the terms of the GNU General Public License as published by
 *     the Free Software Foundation, either version 3 of the License, or
 *     (at your option) any later version.
 *
 *     This program is distributed in the hope that it will be useful,
 *     but WITHOUT ANY WARRANTY; without even the implied warranty of
 *     MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *     GNU General Public License for more details.
 *
 *     You should have received a copy of the GNU General Public License
 *     along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */

package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main page
 */

public class Welcome extends JFrame implements ActionListener {
    private final JButton Initial;
    private final JButton Random;
    private final JButton User_define;
    Initial frameInitial = new Initial();
    Random frameRandom = new Random();
    User_define frameUser = new User_define();

    public Welcome() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setSize(1150, 900);
        this.setTitle("Craft World");
        this.setLocation(185, 45);

        JPanel panelWelcome = new JPanel();
        JLabel labelWelcome = new JLabel("Welcome to Craft World!");
        Font fontWelcome = new Font("Calibri", Font.PLAIN, 30);
        labelWelcome.setFont(fontWelcome);
        panelWelcome.add(labelWelcome);

        JPanel panelSelect = new JPanel();
        JLabel labelSelect = new JLabel("Select game version:");
        Font fontSelect = new Font("Calibri", Font.PLAIN, 22);
        labelSelect.setFont(fontSelect);
        panelSelect.add(labelSelect);

        JPanel panelInitial = new JPanel();
        Initial = new JButton("Initial");
        Font fontInitial = new Font("Calibri", Font.PLAIN, 22);
        Initial.setFont(fontInitial);
        panelInitial.add(Initial);

        JPanel panelRandom = new JPanel();
        Random = new JButton("Random");
        Font fontRandom = new Font("Calibri", Font.PLAIN, 22);
        Random.setFont(fontRandom);
        panelRandom.add(Random);

        JPanel panelUser = new JPanel();
        User_define = new JButton("User_define");
        Font fontUser = new Font("Calibri", Font.PLAIN, 22);
        User_define.setFont(fontUser);
        panelUser.add(User_define);

        Box homepage = Box.createVerticalBox();
        homepage.add(panelWelcome);
        homepage.add(panelSelect);
        homepage.add(panelInitial);
        homepage.add(panelRandom);
        homepage.add(panelUser);
        this.add(homepage, BorderLayout.CENTER);

        this.setVisible(true);

        Initial.addActionListener(this);
        Random.addActionListener(this);
        User_define.addActionListener(this);
    }

    public static void main(String[] args) {
        new Welcome();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Initial) {
            frameInitial.setVisible(true);
            this.setVisible(false);
        }
        if (e.getSource() == Random) {
            frameRandom.setVisible(true);
            this.setVisible(false);
        }
        if (e.getSource() == User_define) {
            frameUser.setVisible(true);
            this.setVisible(false);
        }
    }
}