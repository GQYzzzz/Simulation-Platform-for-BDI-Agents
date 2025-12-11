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

import agent.Agent;
import env.Environment;
import env.FileReader;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Objects;

import static env.FileReader.readFromFile;

/**
 * Generate a map based on user files
 */

public class User_define extends JFrame {
    private static int clickCount = 0;
    private static int realCount = 0;
    private static int backCount = 0;
    private static int num = 0;
    private static int runTime = 0;
    private static int ifFindAgent = 0;
    private static int simuCount = 0;
    private static int addinput = 0;
    private final int[] stepArray = new int[500];
    private final JButton[][] buttons;
    int rows = 9;
    int cols = 7;
    String actionStr;
    Environment actualEnv;
    JLabel label0 = new JLabel();
    JLabel label1 = new JLabel("Agents' belief base:");
    JLabel label2 = new JLabel();
    JLabel label3 = new JLabel();
    JLabel label4 = new JLabel("Agents' goal stack:");
    JLabel label5 = new JLabel();
    JLabel label6 = new JLabel();
    Environment env;
    private int firstTime = 0;
    private String beliefLabel = "", goalLabel = "";
    private String tt = "";
    private String[] beliefArray = new String[500];
    private String[] goalArray = new String[500];
    private String redType = "", blueType = "", yellowType = "", greenType = "", whiteType = "";
    private int setRed = 0, setBlue = 0, setYellow = 0, setGreen = 0, setWhite = 0;
    private int redRange = 0, blueRange = 0, yellowRange = 0, greenRange = 0, whiteRange = 0;
    private String input = "";
    private String sensered = "", senseblue = "", senseyellow = "", sensegreen = "", sensewhite = "";
    private String envString = "";
    private String userAddress = "", userAddress1 = "";
    private ImageIcon blue_agent, green_agent, red_agent, white_agent, yellow_agent, grassIcon, gemIcon, goldIcon, ironIcon, treeIcon, factory, workbench, tree_red_agent, tree_blue_agent, tree_yellow_agent, tree_green_agent, tree_white_agent;
    private ImageIcon iron_red_agent, iron_blue_agent, iron_yellow_agent, iron_green_agent, iron_white_agent, gem_red_agent, gem_blue_agent, gem_yellow_agent, gem_green_agent, gem_white_agent;
    private ImageIcon gold_red_agent, gold_blue_agent, gold_yellow_agent, gold_green_agent, gold_white_agent, fac_red_agent, fac_blue_agent, fac_yellow_agent, fac_green_agent, fac_white_agent, work_red_agent, work_blue_agent, work_yellow_agent, work_green_agent, work_white_agent;
    private ImageIcon red_blue, red_yellow, red_green, red_white, blue_yellow, blue_green, blue_white, yellow_green, yellow_white, green_white;
    private ImageIcon grass_red_agent, grass_blue_agent, grass_yellow_agent, grass_green_agent, grass_white_agent;
    private ImageIcon tree_red_blue, tree_red_yellow, tree_red_green, tree_red_white, tree_blue_yellow, tree_blue_green, tree_blue_white, tree_yellow_green, tree_yellow_white, tree_green_white;
    private ImageIcon fac_red_blue, fac_red_yellow, fac_red_green, fac_red_white, fac_blue_yellow, fac_blue_green, fac_blue_white, fac_yellow_green, fac_yellow_white, fac_green_white;
    private ImageIcon fac_red_blue_yellow, fac_red_blue_green, fac_red_blue_white, fac_red_yellow_green, fac_red_yellow_white, fac_red_green_white, fac_blue_yellow_green, fac_blue_yellow_white, fac_blue_green_white, fac_yellow_green_white;
    private ImageIcon fac_red_blue_yellow_green, fac_red_blue_yellow_white, fac_red_blue_green_white, fac_red_yellow_green_white, fac_blue_yellow_green_white, fac_red_blue_yellow_green_white;
    private ImageIcon work_red_blue, work_red_yellow, work_red_green, work_red_white, work_blue_yellow, work_blue_green, work_blue_white, work_yellow_green, work_yellow_white, work_green_white;
    private ImageIcon work_red_blue_yellow, work_red_blue_green, work_red_blue_white, work_red_yellow_green, work_red_yellow_white, work_red_green_white, work_blue_yellow_green, work_blue_yellow_white, work_blue_green_white, work_yellow_green_white;
    private ImageIcon work_red_blue_yellow_green, work_red_blue_yellow_white, work_red_blue_green_white, work_red_yellow_green_white, work_blue_yellow_green_white, work_red_blue_yellow_green_white;
    private JLabel notificationLabel;
    private Timer notificationTimer;
    private ObjectEditorMouseListener mouseListener;
    private ObjectEditorMouseListener mouseListener1;
    private Timer timer1s;

    public User_define() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setSize(1150, 900);
        this.setLocation(185, 45);

        buttons = new JButton[rows][cols];
        blue_agent = new ImageIcon("res/picture/blue_agent.jpg");
        Image blue1 = blue_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        blue_agent = new ImageIcon(blue1);

        green_agent = new ImageIcon("res/picture/green_agent.jpg");
        Image green1 = green_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        green_agent = new ImageIcon(green1);

        red_agent = new ImageIcon("res/picture/red_agent.jpg");
        Image red1 = red_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        red_agent = new ImageIcon(red1);

        white_agent = new ImageIcon("res/picture/white_agent.jpg");
        Image white1 = white_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        white_agent = new ImageIcon(white1);

        yellow_agent = new ImageIcon("res/picture/yellow_agent.jpg");
        Image yellow1 = yellow_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        yellow_agent = new ImageIcon(yellow1);

        grassIcon = new ImageIcon("res/picture/grass.jpg");
        Image grass1 = grassIcon.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        grassIcon = new ImageIcon(grass1);

        gemIcon = new ImageIcon("res/picture/gem.jpg");
        Image gem1 = gemIcon.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        gemIcon = new ImageIcon(gem1);

        goldIcon = new ImageIcon("res/picture/gold.jpg");
        Image gold1 = goldIcon.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        goldIcon = new ImageIcon(gold1);

        ironIcon = new ImageIcon("res/picture/iron.jpg");
        Image iron1 = ironIcon.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        ironIcon = new ImageIcon(iron1);

        treeIcon = new ImageIcon("res/picture/tree.jpg");
        Image tree1 = treeIcon.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        treeIcon = new ImageIcon(tree1);

        factory = new ImageIcon("res/picture/factory.jpg");
        Image fac1 = factory.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        factory = new ImageIcon(fac1);

        workbench = new ImageIcon("res/picture/workbench.jpg");
        Image work1 = workbench.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        workbench = new ImageIcon(work1);

        tree_red_agent = new ImageIcon("res/picture/tree+red_agent.jpg");
        Image tree_red = tree_red_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_red_agent = new ImageIcon(tree_red);

        tree_blue_agent = new ImageIcon("res/picture/tree+blue_agent.jpg");
        Image tree_blue = tree_blue_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_blue_agent = new ImageIcon(tree_blue);

        tree_yellow_agent = new ImageIcon("res/picture/tree+yellow_agent.jpg");
        Image tree_yellow = tree_yellow_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_yellow_agent = new ImageIcon(tree_yellow);

        tree_green_agent = new ImageIcon("res/picture/tree+green_agent.jpg");
        Image tree_green = tree_green_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_green_agent = new ImageIcon(tree_green);

        tree_white_agent = new ImageIcon("res/picture/tree+white_agent.jpg");
        Image tree_white = tree_white_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_white_agent = new ImageIcon(tree_white);

        iron_red_agent = new ImageIcon("res/picture/iron+red_agent.jpg");
        Image iron_red = iron_red_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        iron_red_agent = new ImageIcon(iron_red);

        iron_blue_agent = new ImageIcon("res/picture/iron+blue_agent.jpg");
        Image iron_blue = iron_blue_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        iron_blue_agent = new ImageIcon(iron_blue);

        iron_yellow_agent = new ImageIcon("res/picture/iron+yellow_agent.jpg");
        Image iron_yellow = iron_yellow_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        iron_yellow_agent = new ImageIcon(iron_yellow);

        iron_green_agent = new ImageIcon("res/picture/iron+green_agent.jpg");
        Image iron_green = iron_green_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        iron_green_agent = new ImageIcon(iron_green);

        iron_white_agent = new ImageIcon("res/picture/iron+white_agent.jpg");
        Image iron_white = iron_white_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        iron_white_agent = new ImageIcon(iron_white);

        gem_red_agent = new ImageIcon("res/picture/gem+red_agent.jpg");
        Image gem_red = gem_red_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        gem_red_agent = new ImageIcon(gem_red);

        gem_blue_agent = new ImageIcon("res/picture/gem+blue_agent.jpg");
        Image gem_blue = gem_blue_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        gem_blue_agent = new ImageIcon(gem_blue);

        gem_yellow_agent = new ImageIcon("res/picture/gem+yellow_agent.jpg");
        Image gem_yellow = gem_yellow_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        gem_yellow_agent = new ImageIcon(gem_yellow);

        gem_green_agent = new ImageIcon("res/picture/gem+green_agent.jpg");
        Image gem_green = gem_green_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        gem_green_agent = new ImageIcon(gem_green);

        gem_white_agent = new ImageIcon("res/picture/gem+white_agent.jpg");
        Image gem_white = gem_white_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        gem_white_agent = new ImageIcon(gem_white);

        gold_red_agent = new ImageIcon("res/picture/gold+red_agent.jpg");
        Image gold_red = gold_red_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        gold_red_agent = new ImageIcon(gold_red);

        gold_blue_agent = new ImageIcon("res/picture/gold+blue_agent.jpg");
        Image gold_blue = gold_blue_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        gold_blue_agent = new ImageIcon(gold_blue);

        gold_yellow_agent = new ImageIcon("res/picture/gold+yellow_agent.jpg");
        Image gold_yellow = gold_yellow_agent.getImage().getScaledInstance(110, 180, Image.SCALE_DEFAULT);
        gold_yellow_agent = new ImageIcon(gold_yellow);

        gold_green_agent = new ImageIcon("res/picture/gold+green_agent.jpg");
        Image gold_green = gold_green_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        gold_green_agent = new ImageIcon(gold_green);

        gold_white_agent = new ImageIcon("res/picture/gold+white_agent.jpg");
        Image gold_white = gold_white_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        gold_white_agent = new ImageIcon(gold_white);

        fac_red_agent = new ImageIcon("res/picture/fac+red_agent.jpg");
        Image fac_red = fac_red_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_agent = new ImageIcon(fac_red);

        fac_blue_agent = new ImageIcon("res/picture/fac+blue_agent.jpg");
        Image fac_blue = fac_blue_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_blue_agent = new ImageIcon(fac_blue);

        fac_yellow_agent = new ImageIcon("res/picture/fac+yellow_agent.jpg");
        Image fac_yellow = fac_yellow_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_yellow_agent = new ImageIcon(fac_yellow);

        fac_green_agent = new ImageIcon("res/picture/fac+green_agent.jpg");
        Image fac_green = fac_green_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_green_agent = new ImageIcon(fac_green);

        fac_white_agent = new ImageIcon("res/picture/fac+white_agent.jpg");
        Image fac_white = fac_white_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_white_agent = new ImageIcon(fac_white);

        work_red_agent = new ImageIcon("res/picture/work+red_agent.jpg");
        Image work_red = work_red_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_agent = new ImageIcon(work_red);

        work_blue_agent = new ImageIcon("res/picture/work+blue_agent.jpg");
        Image work_blue = work_blue_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_blue_agent = new ImageIcon(work_blue);

        work_yellow_agent = new ImageIcon("res/picture/work+yellow_agent.jpg");
        Image work_yellow = work_yellow_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_yellow_agent = new ImageIcon(work_yellow);

        work_green_agent = new ImageIcon("res/picture/work+green_agent.jpg");
        Image work_green = work_green_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_green_agent = new ImageIcon(work_green);

        work_white_agent = new ImageIcon("res/picture/work+white_agent.jpg");
        Image work_white = work_white_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_white_agent = new ImageIcon(work_white);

        red_blue = new ImageIcon("res/picture/red_blue.jpg");
        Image redblue = red_blue.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        red_blue = new ImageIcon(redblue);

        red_yellow = new ImageIcon("res/picture/red_yellow.jpg");
        Image redyellow = red_yellow.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        red_yellow = new ImageIcon(redyellow);

        red_green = new ImageIcon("res/picture/red_green.jpg");
        Image redgreen = red_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        red_green = new ImageIcon(redgreen);

        red_white = new ImageIcon("res/picture/red_white.jpg");
        Image redwhite = red_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        red_white = new ImageIcon(redwhite);

        blue_yellow = new ImageIcon("res/picture/blue_yellow.jpg");
        Image blueyellow = blue_yellow.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        blue_yellow = new ImageIcon(blueyellow);

        blue_green = new ImageIcon("res/picture/blue_green.jpg");
        Image bluegreen = blue_green.getImage().getScaledInstance(110, 180, Image.SCALE_DEFAULT);
        blue_green = new ImageIcon(bluegreen);

        blue_white = new ImageIcon("res/picture/blue_white.jpg");
        Image bluewhite = blue_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        blue_white = new ImageIcon(bluewhite);

        yellow_green = new ImageIcon("res/picture/yellow_green.jpg");
        Image yellowgreen = yellow_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        yellow_green = new ImageIcon(yellowgreen);

        yellow_white = new ImageIcon("res/picture/yellow_white.jpg");
        Image yellowwhite = yellow_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        yellow_white = new ImageIcon(yellowwhite);

        green_white = new ImageIcon("res/picture/green_white.jpg");
        Image greenwhite = green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        green_white = new ImageIcon(greenwhite);

        grass_red_agent = new ImageIcon("res/picture/grass_red_agent.jpg");
        Image grassred = grass_red_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        grass_red_agent = new ImageIcon(grassred);

        grass_blue_agent = new ImageIcon("res/picture/grass_blue_agent.jpg");
        Image grassblue = grass_blue_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        grass_blue_agent = new ImageIcon(grassblue);

        grass_yellow_agent = new ImageIcon("res/picture/grass_yellow_agent.jpg");
        Image grassyellow = grass_yellow_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        grass_yellow_agent = new ImageIcon(grassyellow);

        grass_green_agent = new ImageIcon("res/picture/grass_green_agent.jpg");
        Image grassgreen = grass_green_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        grass_green_agent = new ImageIcon(grassgreen);

        grass_white_agent = new ImageIcon("res/picture/grass_white_agent.jpg");
        Image grasswhite = grass_white_agent.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        grass_white_agent = new ImageIcon(grasswhite);


        tree_red_blue = new ImageIcon("res/picture/tree+red+blue.jpg");
        Image treeRedBlue = tree_red_blue.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_red_blue = new ImageIcon(treeRedBlue);

        tree_red_yellow = new ImageIcon("res/picture/tree+red+yellow.jpg");
        Image treeRedYellow = tree_red_yellow.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_red_yellow = new ImageIcon(treeRedYellow);

        tree_red_green = new ImageIcon("res/picture/tree+red+green.jpg");
        Image treeRedGreen = tree_red_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_red_green = new ImageIcon(treeRedGreen);

        tree_red_white = new ImageIcon("res/picture/tree+red+white.jpg");
        Image treeRedWhite = tree_red_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_red_white = new ImageIcon(treeRedWhite);

        tree_blue_yellow = new ImageIcon("res/picture/tree+blue+yellow.jpg");
        Image treeBlueYellow = tree_blue_yellow.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_blue_yellow = new ImageIcon(treeBlueYellow);

        tree_blue_green = new ImageIcon("res/picture/tree+blue+green.jpg");
        Image treeBlueGreen = tree_blue_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_blue_green = new ImageIcon(treeBlueGreen);

        tree_blue_white = new ImageIcon("res/picture/tree+blue+white.jpg");
        Image treeBlueWhite = tree_blue_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_blue_white = new ImageIcon(treeBlueWhite);

        tree_yellow_green = new ImageIcon("res/picture/tree+yellow+green.jpg");
        Image treeYellowGreen = tree_yellow_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_yellow_green = new ImageIcon(treeYellowGreen);

        tree_yellow_white = new ImageIcon("res/picture/tree+yellow+white.jpg");
        Image treeYellowWhite = tree_yellow_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_yellow_white = new ImageIcon(treeYellowWhite);

        tree_green_white = new ImageIcon("res/picture/tree+green+white.jpg");
        Image treeGreenWhite = tree_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        tree_green_white = new ImageIcon(treeGreenWhite);

        fac_red_blue = new ImageIcon("res/picture/fac+red+blue.jpg");
        Image facRedBlue = fac_red_blue.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_blue = new ImageIcon(facRedBlue);

        fac_red_yellow = new ImageIcon("res/picture/fac+red+yellow.jpg");
        Image facRedYellow = fac_red_yellow.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_yellow = new ImageIcon(facRedYellow);

        fac_red_green = new ImageIcon("res/picture/fac+red+green.jpg");
        Image facRedGreen = fac_red_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_green = new ImageIcon(facRedGreen);

        fac_red_white = new ImageIcon("res/picture/fac+red+white.jpg");
        Image facRedWhite = fac_red_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_white = new ImageIcon(facRedWhite);

        fac_blue_yellow = new ImageIcon("res/picture/fac+blue+yellow.jpg");
        Image facBlueYellow = fac_blue_yellow.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_blue_yellow = new ImageIcon(facBlueYellow);

        fac_blue_green = new ImageIcon("res/picture/fac+blue+green.jpg");
        Image facBlueGreen = fac_blue_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_blue_green = new ImageIcon(facBlueGreen);

        fac_blue_white = new ImageIcon("res/picture/fac+blue+white.jpg");
        Image facBlueWhite = fac_blue_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_blue_white = new ImageIcon(facBlueWhite);

        fac_yellow_green = new ImageIcon("res/picture/fac+yellow+green.jpg");
        Image facYellowGreen = fac_yellow_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_yellow_green = new ImageIcon(facYellowGreen);

        fac_yellow_white = new ImageIcon("res/picture/fac+yellow+white.jpg");
        Image facYellowWhite = fac_yellow_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_yellow_white = new ImageIcon(facYellowWhite);

        fac_green_white = new ImageIcon("res/picture/fac+green+white.jpg");
        Image facGreenWhite = fac_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_green_white = new ImageIcon(facGreenWhite);

        fac_red_blue_yellow = new ImageIcon("res/picture/fac+red+blue+yellow.jpg");
        Image facRedBlueYellow = fac_red_blue_yellow.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_blue_yellow = new ImageIcon(facRedBlueYellow);

        fac_red_blue_green = new ImageIcon("res/picture/fac+red+blue+green.jpg");
        Image facRedBlueGreen = fac_red_blue_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_blue_green = new ImageIcon(facRedBlueGreen);

        fac_red_blue_white = new ImageIcon("res/picture/fac+red+blue+white.jpg");
        Image facRedBlueWhite = fac_red_blue_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_blue_white = new ImageIcon(facRedBlueWhite);

        fac_red_yellow_green = new ImageIcon("res/picture/fac+red+yellow+green.jpg");
        Image facRedYellowGreen = fac_red_yellow_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_yellow_green = new ImageIcon(facRedYellowGreen);

        fac_red_yellow_white = new ImageIcon("res/picture/fac+red+yellow+white.jpg");
        Image facRedYellowWhite = fac_red_yellow_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_yellow_white = new ImageIcon(facRedYellowWhite);

        fac_red_green_white = new ImageIcon("res/picture/fac+red+green+white.jpg");
        Image facRedGreenWhite = fac_red_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_green_white = new ImageIcon(facRedGreenWhite);

        fac_blue_yellow_green = new ImageIcon("res/picture/fac+blue+yellow+green.jpg");
        Image facBlueYellowGreen = fac_blue_yellow_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_blue_yellow_green = new ImageIcon(facBlueYellowGreen);

        fac_blue_yellow_white = new ImageIcon("res/picture/fac+blue+yellow+white.jpg");
        Image facBlueYellowWhite = fac_blue_yellow_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_blue_yellow_white = new ImageIcon(facBlueYellowWhite);

        fac_blue_green_white = new ImageIcon("res/picture/fac+blue+green+white.jpg");
        Image facBlueGreenWhite = fac_blue_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_blue_green_white = new ImageIcon(facBlueGreenWhite);

        fac_yellow_green_white = new ImageIcon("res/picture/fac+yellow+green+white.jpg");
        Image facYellowGreenWhite = fac_yellow_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_yellow_green_white = new ImageIcon(facYellowGreenWhite);

        fac_red_blue_yellow_green = new ImageIcon("res/picture/fac+red+blue+yellow+green.jpg");
        Image facRedBlueYellowGreen = fac_red_blue_yellow_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_blue_yellow_green = new ImageIcon(facRedBlueYellowGreen);

        fac_red_blue_yellow_white = new ImageIcon("res/picture/fac+red+blue+yellow+white.jpg");
        Image facRedBlueYellowWhite = fac_red_blue_yellow_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_blue_yellow_white = new ImageIcon(facRedBlueYellowWhite);

        fac_red_blue_green_white = new ImageIcon("res/picture/fac+red+blue+green+white.jpg");
        Image facRedBlueGreenWhite = fac_red_blue_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_blue_green_white = new ImageIcon(facRedBlueGreenWhite);

        fac_red_yellow_green_white = new ImageIcon("res/picture/fac+red+yellow+green+white.jpg");
        Image facRedYellowGreenWhite = fac_red_yellow_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_yellow_green_white = new ImageIcon(facRedYellowGreenWhite);

        fac_blue_yellow_green_white = new ImageIcon("res/picture/fac+blue+yellow+green+white.jpg");
        Image facBlueYellowGreenWhite = fac_blue_yellow_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_blue_yellow_green_white = new ImageIcon(facBlueYellowGreenWhite);

        fac_red_blue_yellow_green_white = new ImageIcon("res/picture/fac+red+blue+yellow+green+white.jpg");
        Image facRedBlueYellowGreenWhite = fac_red_blue_yellow_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        fac_red_blue_yellow_green_white = new ImageIcon(facRedBlueYellowGreenWhite);


        work_red_blue = new ImageIcon("res/picture/work+red+blue.jpg");
        Image workRedBlue = work_red_blue.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_blue = new ImageIcon(workRedBlue);

        work_red_yellow = new ImageIcon("res/picture/work+red+yellow.jpg");
        Image workRedYellow = work_red_yellow.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_yellow = new ImageIcon(workRedYellow);

        work_red_green = new ImageIcon("res/picture/work+red+green.jpg");
        Image workRedGreen = work_red_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_green = new ImageIcon(workRedGreen);

        work_red_white = new ImageIcon("res/picture/work+red+white.jpg");
        Image workRedWhite = work_red_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_white = new ImageIcon(workRedWhite);

        work_blue_yellow = new ImageIcon("res/picture/work+blue+yellow.jpg");
        Image workBlueYellow = work_blue_yellow.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_blue_yellow = new ImageIcon(workBlueYellow);

        work_blue_green = new ImageIcon("res/picture/work+blue+green.jpg");
        Image workBlueGreen = work_blue_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_blue_green = new ImageIcon(workBlueGreen);

        work_blue_white = new ImageIcon("res/picture/work+blue+white.jpg");
        Image workBlueWhite = work_blue_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_blue_white = new ImageIcon(workBlueWhite);

        work_yellow_green = new ImageIcon("res/picture/work+yellow+green.jpg");
        Image workYellowGreen = work_yellow_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_yellow_green = new ImageIcon(workYellowGreen);

        work_yellow_white = new ImageIcon("res/picture/work+yellow+white.jpg");
        Image workYellowWhite = work_yellow_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_yellow_white = new ImageIcon(workYellowWhite);

        work_green_white = new ImageIcon("res/picture/work+green+white.jpg");
        Image workGreenWhite = work_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_green_white = new ImageIcon(workGreenWhite);

        work_red_blue_yellow = new ImageIcon("res/picture/work+red+blue+yellow.jpg");
        Image workRedBlueYellow = work_red_blue_yellow.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_blue_yellow = new ImageIcon(workRedBlueYellow);

        work_red_blue_green = new ImageIcon("res/picture/work+red+blue+green.jpg");
        Image workRedBlueGreen = work_red_blue_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_blue_green = new ImageIcon(workRedBlueGreen);

        work_red_blue_white = new ImageIcon("res/picture/work+red+blue+white.jpg");
        Image workRedBlueWhite = work_red_blue_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_blue_white = new ImageIcon(workRedBlueWhite);

        work_red_yellow_green = new ImageIcon("res/picture/work+red+yellow+green.jpg");
        Image workRedYellowGreen = work_red_yellow_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_yellow_green = new ImageIcon(workRedYellowGreen);

        work_red_yellow_white = new ImageIcon("res/picture/work+red+yellow+white.jpg");
        Image workRedYellowWhite = work_red_yellow_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_yellow_white = new ImageIcon(workRedYellowWhite);

        work_red_green_white = new ImageIcon("res/picture/work+red+green+white.jpg");
        Image workRedGreenWhite = work_red_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_green_white = new ImageIcon(workRedGreenWhite);

        work_blue_yellow_green = new ImageIcon("res/picture/work+blue+yellow+green.jpg");
        Image workBlueYellowGreen = work_blue_yellow_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_blue_yellow_green = new ImageIcon(workBlueYellowGreen);

        work_blue_yellow_white = new ImageIcon("res/picture/work+blue+yellow+white.jpg");
        Image workBlueYellowWhite = work_blue_yellow_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_blue_yellow_white = new ImageIcon(workBlueYellowWhite);

        work_blue_green_white = new ImageIcon("res/picture/work+blue+green+white.jpg");
        Image workBlueGreenWhite = work_blue_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_blue_green_white = new ImageIcon(workBlueGreenWhite);

        work_yellow_green_white = new ImageIcon("res/picture/work+yellow+green+white.jpg");
        Image workYellowGreenWhite = work_yellow_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_yellow_green_white = new ImageIcon(workYellowGreenWhite);

        work_red_blue_yellow_green = new ImageIcon("res/picture/work+red+blue+yellow+green.jpg");
        Image workRedBlueYellowGreen = work_red_blue_yellow_green.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_blue_yellow_green = new ImageIcon(workRedBlueYellowGreen);

        work_red_blue_yellow_white = new ImageIcon("res/picture/work+red+blue+yellow+white.jpg");
        Image workRedBlueYellowWhite = work_red_blue_yellow_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_blue_yellow_white = new ImageIcon(workRedBlueYellowWhite);

        work_red_blue_green_white = new ImageIcon("res/picture/work+red+blue+green+white.jpg");
        Image workRedBlueGreenWhite = work_red_blue_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_blue_green_white = new ImageIcon(workRedBlueGreenWhite);

        work_red_yellow_green_white = new ImageIcon("res/picture/work+red+yellow+green+white.jpg");
        Image workRedYellowGreenWhite = work_red_yellow_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_yellow_green_white = new ImageIcon(workRedYellowGreenWhite);

        work_blue_yellow_green_white = new ImageIcon("res/picture/fac+blue+yellow+green+white.jpg");
        Image workBlueYellowGreenWhite = work_blue_yellow_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_blue_yellow_green_white = new ImageIcon(workBlueYellowGreenWhite);

        work_red_blue_yellow_green_white = new ImageIcon("res/picture/work+red+blue+yellow+green+white.jpg");
        Image workRedBlueYellowGreenWhite = work_red_blue_yellow_green_white.getImage().getScaledInstance(110, 80, Image.SCALE_DEFAULT);
        work_red_blue_yellow_green_white = new ImageIcon(workRedBlueYellowGreenWhite);


        JPanel panelLabel = new JPanel();
        JLabel labelSelect = new JLabel("Please select your file:");
        Font fontSelect = new Font("Calibri", Font.PLAIN, 25);
        labelSelect.setFont(fontSelect);
        panelLabel.add(labelSelect);

        JPanel panelChoose = new JPanel();
        JLabel labelChoose = new JLabel();
        Font fontChoose = new Font("Calibri", Font.PLAIN, 13);
        labelChoose.setFont(fontChoose);
        // JTextArea address = new JTextArea(2,20);
        panelChoose.add(labelChoose);

        JButton view = new JButton("View env File");
        Font fontView = new Font("Calibri", Font.PLAIN, 20);
        view.setFont(fontView);
        panelChoose.add(view);

        JPanel panelChoose1 = new JPanel();
        JLabel labelChoose1 = new JLabel();
        Font fontChoose1 = new Font("Calibri", Font.PLAIN, 13);
        labelChoose1.setFont(fontChoose1);
        // JTextArea address = new JTextArea(2,20);
        panelChoose1.add(labelChoose1);

        JButton view1 = new JButton("View agent File");
        Font fontView1 = new Font("Calibri", Font.PLAIN, 20);
        view1.setFont(fontView1);
        panelChoose1.add(view1);


        JPanel panelHome = new JPanel();
        JButton back = new JButton("Home");
        Font fontHome = new Font("Calibri", Font.PLAIN, 20);
        back.setFont(fontHome);
        panelHome.add(back);

        JPanel panelConfirm = new JPanel();
        JButton confirm = new JButton("Confirm");
        Font fontConfirm = new Font("Calibri", Font.PLAIN, 20);
        confirm.setFont(fontConfirm);
        panelConfirm.add(confirm);
        panelConfirm.setVisible(false);

        // Set action when clicking button "View"
        view.addActionListener((e) -> {
            JFileChooser chooser = new JFileChooser();
            int ret = chooser.showOpenDialog(this);
            if (ret == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                labelChoose.setText(file.getAbsolutePath());
                userAddress = file.getAbsolutePath();
                panelConfirm.setVisible(true);
            }
        });

        // Set action when clicking button "View1"
        view1.addActionListener((e) -> {
            JFileChooser chooser1 = new JFileChooser();
            int ret1 = chooser1.showOpenDialog(this);
            if (ret1 == JFileChooser.APPROVE_OPTION) {
                File file1 = chooser1.getSelectedFile();
                labelChoose1.setText(file1.getAbsolutePath());
                userAddress1 = file1.getAbsolutePath();
                panelConfirm.setVisible(true);
            }
        });

        Box userPage = Box.createVerticalBox();
        userPage.add(panelLabel);
        userPage.add(panelChoose);
        userPage.add(panelChoose1);
        userPage.add(panelConfirm);
        userPage.add(panelHome);
        this.add(userPage, BorderLayout.CENTER);

        back.addActionListener(e -> {
            new Welcome();
            setVisible(false);
        });

        this.setVisible(false);

        // the page for "confirm", which is the map of world

        JButton buttonRun = new JButton("Run");
        Font fontRun = new Font("Calibri", Font.PLAIN, 20);
        buttonRun.setFont(fontRun);
        JButton buttonHome = new JButton("Home");
        Font font = new Font("Calibri", Font.PLAIN, 20);
        buttonHome.setFont(font);


        // set action when clicking button "Confirm", which jump to game page
        confirm.addActionListener((e) -> {
            userPage.setVisible(false);
            remove(userPage);
            setLayout(new GridLayout(rows + 1, cols + 1));
            runGame();

            initializeNotification();

            mouseListener = new ObjectEditorMouseListener();
            getContentPane().addMouseListener(mouseListener);

            mouseListener1 = new ObjectEditorMouseListener();
            getContentPane().addMouseListener(mouseListener1);
        });
    }

    /**
     * Splice Jbuttons together to form a 7 * 7 map
     */

    public void initializeButtons() {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (row == rows - 2) {
                    if (col == 0) {
                        add(label0);
                    }
                    if (col == 1) {
                        add(label1);
                    }
                    if (col == 2) {
                        add(label2);
                    }
                    if (col == 3) {
                        add(label3);
                    }
                    if (col == 4) {
                        add(label4);
                    }
                    if (col == 5) {
                        add(label5);
                    }
                    if (col == 6) {
                        add(label6);
                    }
                } else if (row < rows - 1) {
                    buttons[row][col] = new JButton();
                    buttons[row][col].addMouseListener(new ObjectEditorButtonMouseListener(row, col));
                    Dimension buttonSize = new Dimension(80, 80);
                    buttons[row][col].setPreferredSize(buttonSize);
                    add(buttons[row][col]);
                    if (row == rows - 2) {
                        buttons[row][col].setVisible(false);
                    }
                }
            }

        }

    }

    /**
     * Use of function keys below the map
     */

    private void runGame() {
        if (Objects.equals(userAddress, "")) {
            env = readFromFile("config/env.txt");
        } else {
            env = readFromFile(userAddress);
        }
        if (Objects.equals(userAddress1, "")) {
            FileReader.readAgentFromFile("config/agent.txt", env);
        } else {
            FileReader.readAgentFromFile(userAddress1, env);
        }
        actualEnv = env;
        String envStr = "";
        envString = env.print_initial();         // The string that contain belief base, which is "Have(...)"
        // System.out.println(envStr);
        if (!envString.contains("Have")) {
            envStr = envString;
        } else {
            for (int i = 0; i < envString.length(); i++) {
                if (envString.charAt(i) == 'H') {
                    envStr = envString.substring(0, i);
                }
            }
        }
        // System.out.println("initial env string:" + envStr);


        String labelBelief = "";

        if (envString.contains("Have(red_agent")) {
            if (firstTime == 1) labelBelief += "<br>";
            firstTime = 1;
            labelBelief += "red:";
            if (envString.contains("Have(red_agent,wood)")) labelBelief += "wood;";
            if (envString.contains("Have(red_agent,ironaxe)")) labelBelief += "iron axe;";
            if (envString.contains("Have(red_agent,goldenaxe)")) labelBelief += "golden axe;";
            if (envString.contains("Have(red_agent,gemaxe)")) labelBelief += "gem axe;";
            if (envString.contains("Have(red_agent,bed)")) labelBelief += "bed;";
            if (envString.contains("Have(red_agent,bridge)")) labelBelief += "bridge;";
            if (envString.contains("Have(red_agent,cloth)")) labelBelief += "cloth;";
        } else if (envStr.contains("red_agent")) {
            if (firstTime == 1) labelBelief += "<br>";
            firstTime = 1;
            labelBelief += "red:null";
        }
        if (envString.contains("Have(blue_agent")) {
            if (firstTime == 1) labelBelief += "<br>";
            firstTime = 1;
            labelBelief += "blue:";
            if (envString.contains("Have(blue_agent,wood)")) labelBelief += "wood;";
            if (envString.contains("Have(blue_agent,ironaxe)")) labelBelief += "iron axe;";
            if (envString.contains("Have(blue_agent,goldenaxe)")) labelBelief += "golden axe;";
            if (envString.contains("Have(blue_agent,gemaxe)")) labelBelief += "gem axe;";
            if (envString.contains("Have(blue_agent,bed)")) labelBelief += "bed;";
            if (envString.contains("Have(blue_agent,bridge)")) labelBelief += "bridge;";
            if (envString.contains("Have(blue_agent,cloth)")) labelBelief += "cloth;";
        } else if (envStr.contains("blue_agent")) {
            if (firstTime == 1) labelBelief += "<br>";
            firstTime = 1;
            labelBelief += "blue:null";
        }
        if (envString.contains("Have(yellow_agent")) {
            if (firstTime == 1) {
                labelBelief += "<br>";
            }
            firstTime = 1;
            labelBelief += "yellow:";
            if (envString.contains("Have(yellow_agent,wood)")) labelBelief += "wood;";
            if (envString.contains("Have(yellow_agent,ironaxe)")) labelBelief += "iron axe;";
            if (envString.contains("Have(yellow_agent,goldenaxe)")) labelBelief += "golden axe;";
            if (envString.contains("Have(yellow_agent,gemaxe)")) labelBelief += "gem axe;";
            if (envString.contains("Have(yellow_agent,bed)")) labelBelief += "bed;";
            if (envString.contains("Have(yellow_agent,bridge)")) labelBelief += "bridge;";
            if (envString.contains("Have(yellow_agent,cloth)")) labelBelief += "cloth;";
        } else if (envStr.contains("yellow_agent")) {
            if (firstTime == 1) labelBelief += "<br>";
            firstTime = 1;
            labelBelief += "yellow:null";
        }
        if (envString.contains("Have(green_agent")) {
            if (firstTime == 1) labelBelief += "<br>";
            firstTime = 1;
            labelBelief += "green:";
            if (envString.contains("Have(green_agent,wood)")) labelBelief += "wood;";
            if (envString.contains("Have(green_agent,ironaxe)")) labelBelief += "iron axe;";
            if (envString.contains("Have(green_agent,goldenaxe)")) labelBelief += "golden axe;";
            if (envString.contains("Have(green_agent,gemaxe)")) labelBelief += "gem axe;";
            if (envString.contains("Have(green_agent,bed)")) labelBelief += "bed;";
            if (envString.contains("Have(green_agent,bridge)")) labelBelief += "bridge;";
            if (envString.contains("Have(green_agent,cloth)")) labelBelief += "cloth;";
        } else if (envStr.contains("green_agent")) {
            if (firstTime == 1) labelBelief += "<br>";
            firstTime = 1;
            labelBelief += "green:null";
        }
        if (envString.contains("Have(white_agent")) {
            if (firstTime == 1) labelBelief += "<br>";
            firstTime = 1;
            labelBelief += "white:";
            if (envString.contains("Have(white_agent,wood)")) labelBelief += "wood;";
            if (envString.contains("Have(white_agent,ironaxe)")) labelBelief += "iron axe;";
            if (envString.contains("Have(white_agent,goldenaxe)")) labelBelief += "golden axe;";
            if (envString.contains("Have(white_agent,gemaxe)")) labelBelief += "gem axe;";
            if (envString.contains("Have(white_agent,bed)")) labelBelief += "bed;";
            if (envString.contains("Have(white_agent,bridge)")) labelBelief += "bridge;";
            if (envString.contains("Have(white_agent,cloth)")) labelBelief += "cloth;";
        } else if (envStr.contains("white_agent")) {
            if (firstTime == 1) labelBelief += "<br>";
            firstTime = 1;
            labelBelief += "white:null";
        }

        label2.setText("<html>" + labelBelief + "<html>");

        ArrayList<String> list = new ArrayList<>();

        int start = 0;
        while (start < envStr.length()) {
            int plus = envStr.indexOf("+", start);
            int end = envStr.indexOf(")", start) + 1;
            if (plus != -1 && plus < end) {
                String substring = envStr.substring(plus + 1, end);
                list.add(substring);
                start = end;
            } else {
                start++;
            }
        }

        initializeButtons();
        // Show initial map
        showPicture(list);

        int row = rows - 1;
        Dimension buttonSize = new Dimension(80, 80);
        JButton buttonSet = new JButton("Set already");
        JButton buttonHome = new JButton("Home");
        buttonHome.setPreferredSize(buttonSize);
        JButton buttonNext = new JButton("Next");
        buttonNext.setPreferredSize(buttonSize);
        JButton buttonRun = new JButton("Run");
        buttonRun.setPreferredSize(buttonSize);
        JButton buttonBack = new JButton("Back");
        buttonBack.setPreferredSize(buttonSize);
        for (int col = 0; col < cols; col++) {
            if (col == 4) {         // Next
                add(buttonNext);
            } else if (col == 5) {      // Back
                add(buttonBack);
            } else if (col == 6) {      // Home
                add(buttonHome);
            } else if (col == 3) {      // Run
                add(buttonRun);
            } else if (col == 1) {      // Run
                add(buttonSet);
            } else if (col == 2) {      // Run
                JLabel labelPos2 = new JLabel("       --->");
                Font fontPos = new Font("Calibri", Font.PLAIN, 20);
                labelPos2.setFont(fontPos);
                add(labelPos2);
            } else if (col == 0) {
                JPanel set = new JPanel();
                //Box set = Box.createVerticalBox();
                JLabel labelSet1 = new JLabel("Set goals first");
                Font fontEnter1 = new Font("Calibri", Font.PLAIN, 13);
                labelSet1.setFont(fontEnter1);
                set.add(labelSet1);
                JLabel labelSet2 = new JLabel("before playing by");
                Font fontEnter2 = new Font("Calibri", Font.PLAIN, 13);
                labelSet2.setFont(fontEnter2);
                set.add(labelSet2);
                JLabel labelSet3 = new JLabel("left clicking agents:");
                Font fontEnter3 = new Font("Calibri", Font.PLAIN, 13);
                labelSet3.setFont(fontEnter3);
                set.add(labelSet3);
                add(set);
            } else {
                buttons[row][col] = new JButton();
                buttons[row][col].setVisible(false);
                buttons[row][col].setPreferredSize(buttonSize);
                add(buttons[row][col]);
            }
        }

        // Set action when clicking button "Home"
        buttonHome.addActionListener((e) -> {
            clickCount = 0;
            realCount = 0;
            backCount = 0;
            num = 0;
            runTime = 0;
            sensered = "";
            senseblue = "";
            senseyellow = "";
            sensegreen = "";
            sensewhite = "";
            input = "";
            addinput = 0;
            ifFindAgent = 0;
            envString = "";

            redType = "";
            blueType = "";
            yellowType = "";
            greenType = "";
            whiteType = "";
            setRed = 0;
            setBlue = 0;
            setYellow = 0;
            setGreen = 0;
            setWhite = 0;
            redRange = 0;
            blueRange = 0;
            yellowRange = 0;
            greenRange = 0;
            whiteRange = 0;

            beliefLabel = "";
            goalLabel = "";
            tt = "";
            simuCount = 0;
            beliefArray = null;
            goalArray = null;
            new Welcome();
            this.setVisible(false);

        });

        // when clicking "set"
        buttonSet.addActionListener(e -> {
            // System.out.println("111所有agents：" + env.agents.size());
            env.findAgent(input);
            ifFindAgent = 1;
            // System.out.println("所有agents：" + env.agents.size());


            StringBuilder build = new StringBuilder();
            actionStr = "";
            simuCount = 0;

            String beliefInitial = showBelief();
            label2.setText("<html>" + beliefInitial + "<html>");
            label5.setText("<html>" + showGoal() + "<html>");
            while (!env.check_end()) {
                tt = env.predicateToStr(env.simulate(false));
                build.append(tt);
                int ll = 0;
                for (int i = 0; i < tt.length(); i++) {
                    if (tt.charAt(i) == '+' || tt.charAt(i) == '-') {
                        ll++;       // ll is the number of steps of each simulation
                    }
                }
                stepArray[simuCount] = ll;
                beliefArray[simuCount] = showBelief();
                goalArray[simuCount] = showGoal();
                simuCount++;
            }
            actionStr = build.toString();
            // System.out.println("final action str：" + actionStr);

            for (int l = 0; l < actionStr.length(); l++) {
                if (actionStr.charAt(l) == '+' || actionStr.charAt(l) == '-') {
                    num++;      // num is the number of steps in all actions
                }
            }

            // when clicking "Next"
            buttonNext.addActionListener(e1 -> {
                if (backCount != 0) {
                    clickCount = realCount;
                }
                clickCount++;

                if (clickCount <= num) {


                    int count = 0;
                    //int startIndex = 0;

                    int indx3 = 0, indx4 = 0;

                    for (int temp = 0; temp < actionStr.length(); temp++) {
                        if (actionStr.charAt(temp) == ')') {
                            indx3 = temp;
                            if (count == clickCount) {
                                break;
                            }
                        }
                        if (actionStr.charAt(temp) == '+' || actionStr.charAt(temp) == '-') {
                            indx4 = temp;
                            count++;
                        }

                    }
                    String change = actionStr.substring(indx4 + 1, indx3 + 1);
                    ArrayList<String> tmpList = new ArrayList<>();
                    tmpList.add(change);
                    if (actionStr.charAt(indx4) == '+') {
                        showPicture(tmpList);
                    }
                    if (actionStr.charAt(indx4) == '-') {
                        removePicture(tmpList);
                    }

                    int stepSum = 0;
                    for (int i = 0; i <= simuCount; i++) {
                        stepSum += stepArray[i];
                        if (clickCount == stepSum) {
                            label2.setText("<html>" + beliefArray[i] + "<html>");
                            label5.setText("<html>" + goalArray[i] + "<html>");
                            break;
                        }
                    }
                    if (indx3 == actionStr.length() - 1) {
                        label2.setText("<html>" + showBelief() + "<html>");
                        label5.setText("<html>" + showGoal() + "<html>");
                    }


                } else {              // the case: clickCount > 5
                    //realCount = num;
                    clickCount--;
                }
                backCount = 0;

            });

            // when clicking "Back"
            buttonBack.addActionListener(e12 -> {

                backCount++;
                realCount = clickCount - backCount;
                int counter = 0;
                int idx1 = 0, idx2 = 0;
                if (realCount >= 0) {
                    for (int temp = 0; temp < actionStr.length(); temp++) {
                        if (actionStr.charAt(temp) == ')') {
                            idx1 = temp;
                            if (counter == realCount + 1) {
                                break;
                            }
                        }
                        if (actionStr.charAt(temp) == '+' || actionStr.charAt(temp) == '-') {
                            idx2 = temp;
                            counter++;
                        }

                    }

                    String change = actionStr.substring(idx2 + 1, idx1 + 1);
                    ArrayList<String> backList = new ArrayList<>();
                    backList.add(change);
                    if (actionStr.charAt(idx2) == '+') {
                        removePicture(backList);
                    }
                    if (actionStr.charAt(idx2) == '-') {
                        showPicture(backList);
                    }

                } else {          // the case: realCount < 0
                    realCount = 0;
                }

            });

            // when clicking "Run"
            buttonRun.addActionListener(e13 -> {
                timer1s = new Timer(1000, e131 -> {
                    int tempCount = 0;

                    if (runTime < num) {
                        // set a timer, run once a time
                        runTime++;

                        int indx3 = 0, indx4 = 0;

                        for (int temp = 0; temp < actionStr.length(); temp++) {
                            if (actionStr.charAt(temp) == ')') {
                                indx3 = temp;
                                if (tempCount == runTime) {
                                    break;
                                }
                            }
                            if (actionStr.charAt(temp) == '+' || actionStr.charAt(temp) == '-') {
                                indx4 = temp;
                                tempCount++;
                            }

                        }
                        String change = actionStr.substring(indx4 + 1, indx3 + 1);
                        ArrayList<String> tmpList = new ArrayList<>();
                        tmpList.add(change);
                        if (actionStr.charAt(indx4) == '+') {
                            showPicture(tmpList);
                        }
                        if (actionStr.charAt(indx4) == '-') {
                            removePicture(tmpList);
                        }

                        int stepSum = 0;
                        for (int i = 0; i <= simuCount; i++) {
                            stepSum += stepArray[i];
                            if (runTime == stepSum) {
                                label2.setText("<html>" + beliefArray[i] + "<html>");
                                label5.setText("<html>" + goalArray[i] + "<html>");
                                break;
                            }
                        }

                        if (indx3 == actionStr.length() - 1) {
                            label2.setText("<html>" + showBelief() + "<html>");
                            label5.setText("<html>" + showGoal() + "<html>");
                        }

                    } else {
                        timer1s.stop();
                    }


                });

                // 启动定时器
                timer1s.start();

            });


            int startIndex = 0;
            while (startIndex < actionStr.length()) {
                int plusIndex = actionStr.indexOf("+", startIndex);
                int minusIndex = actionStr.indexOf("-", startIndex);
                int endIndex = actionStr.indexOf(")", startIndex) + 1;

                if (plusIndex != -1 && plusIndex < endIndex) {
                    String substring = actionStr.substring(plusIndex + 1, endIndex);
                    list.add(substring);
                    startIndex = endIndex;
                } else if (minusIndex != -1 && minusIndex < endIndex) {
                    String substring = actionStr.substring(minusIndex + 1, endIndex);
                    list.remove(substring);
                    startIndex = endIndex;
                } else {
                    startIndex++;
                }
            }
        });


    }

    /**
     * Attach images to buttons as needed
     *
     * @param list
     */

    public void showPicture(ArrayList<String> list) {
        for (String listStr : list) {
            int index1 = 0;
            int index2 = 0;
            int index3 = 0;
            for (int k = 0; k < listStr.length(); k++) {
                if (listStr.charAt(k) == '(') {
                    index1 = k;
                }
                if (listStr.charAt(k) == ')') {
                    index2 = k;
                }
                if (listStr.charAt(k) == ',') {
                    index3 = k;
                }
            }
            String name = listStr.substring(0, index1);
            int xx = Integer.parseInt(listStr.substring(index1 + 1, index3));
            int yy = Integer.parseInt(listStr.substring(index3 + 1, index2));
            buttons[xx][yy].setSize(80, 80);
            if (buttons[xx][yy].getIcon() == null) {
                if (name.equals("tree")) {
                    buttons[xx][yy].setIcon(treeIcon);
                }
                if (name.equals("grass")) {
                    buttons[xx][yy].setIcon(grassIcon);
                }
                if (name.equals("iron")) {
                    buttons[xx][yy].setIcon(ironIcon);
                }
                if (name.equals("gem")) {
                    buttons[xx][yy].setIcon(gemIcon);
                }
                if (name.equals("gold")) {
                    buttons[xx][yy].setIcon(goldIcon);
                }
                if (name.equals("factory")) {
                    buttons[xx][yy].setIcon(factory);
                }
                if (name.equals("workbench")) {
                    buttons[xx][yy].setIcon(workbench);
                }
                if (name.equals("red_agent")) {
                    Image temp1 = red_agent.getImage().getScaledInstance(buttons[xx][yy].getWidth(), buttons[xx][yy].getHeight(), Image.SCALE_DEFAULT);
                    red_agent = new ImageIcon(temp1);
                    buttons[xx][yy].setIcon(red_agent);
                }
                if (name.equals("blue_agent")) {
                    Image temp1 = blue_agent.getImage().getScaledInstance(buttons[xx][yy].getWidth(), buttons[xx][yy].getHeight(), Image.SCALE_DEFAULT);
                    blue_agent = new ImageIcon(temp1);
                    buttons[xx][yy].setIcon(blue_agent);
                }
                if (name.equals("green_agent")) {
                    Image temp1 = green_agent.getImage().getScaledInstance(buttons[xx][yy].getWidth(), buttons[xx][yy].getHeight(), Image.SCALE_DEFAULT);
                    green_agent = new ImageIcon(temp1);
                    buttons[xx][yy].setIcon(green_agent);
                }
                if (name.equals("white_agent")) {
                    Image temp1 = white_agent.getImage().getScaledInstance(buttons[xx][yy].getWidth(), buttons[xx][yy].getHeight(), Image.SCALE_DEFAULT);
                    white_agent = new ImageIcon(temp1);
                    buttons[xx][yy].setIcon(white_agent);
                }
                if (name.equals("yellow_agent")) {
                    Image temp1 = yellow_agent.getImage().getScaledInstance(buttons[xx][yy].getWidth(), buttons[xx][yy].getHeight(), Image.SCALE_DEFAULT);
                    yellow_agent = new ImageIcon(temp1);
                    buttons[xx][yy].setIcon(yellow_agent);
                }
            } else {        // the button already has a picture
                Icon hasIcon = buttons[xx][yy].getIcon();
                if (hasIcon == treeIcon && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_red_agent);
                }
                if (hasIcon == treeIcon && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_blue_agent);
                }
                if (hasIcon == treeIcon && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_yellow_agent);
                }
                if (hasIcon == treeIcon && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_green_agent);
                }
                if (hasIcon == treeIcon && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_white_agent);
                }
                if (hasIcon == grassIcon && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(grass_red_agent);
                }
                if (hasIcon == grassIcon && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(grass_blue_agent);
                }
                if (hasIcon == grassIcon && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(grass_yellow_agent);
                }
                if (hasIcon == grassIcon && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(grass_green_agent);
                }
                if (hasIcon == grassIcon && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(grass_white_agent);
                }
                if (hasIcon == ironIcon && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(iron_red_agent);
                }
                if (hasIcon == ironIcon && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(iron_blue_agent);
                }
                if (hasIcon == ironIcon && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(iron_yellow_agent);
                }
                if (hasIcon == ironIcon && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(iron_green_agent);
                }
                if (hasIcon == ironIcon && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(iron_white_agent);
                }
                if (hasIcon == gemIcon && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gem_red_agent);
                }
                if (hasIcon == gemIcon && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gem_blue_agent);
                }
                if (hasIcon == gemIcon && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gem_yellow_agent);
                }
                if (hasIcon == gemIcon && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gem_green_agent);
                }
                if (hasIcon == gemIcon && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gem_white_agent);
                }
                if (hasIcon == goldIcon && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gold_red_agent);
                }
                if (hasIcon == goldIcon && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gold_blue_agent);
                }
                if (hasIcon == goldIcon && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gold_yellow_agent);
                }
                if (hasIcon == goldIcon && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gold_green_agent);
                }
                if (hasIcon == goldIcon && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gold_white_agent);
                }
                if (hasIcon == factory && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_agent);
                }
                if (hasIcon == factory && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_agent);
                }
                if (hasIcon == factory && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_yellow_agent);
                }
                if (hasIcon == factory && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_green_agent);
                }
                if (hasIcon == factory && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_white_agent);
                }
                if (hasIcon == workbench && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_agent);
                }
                if (hasIcon == workbench && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_agent);
                }
                if (hasIcon == workbench && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_yellow_agent);
                }
                if (hasIcon == workbench && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_green_agent);
                }
                if (hasIcon == workbench && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_white_agent);
                }
                // agent plus objects
                if (hasIcon == red_agent && name.equals("tree")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_red_agent);
                }
                if (hasIcon == red_agent && name.equals("grass")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(grass_red_agent);
                }
                if (hasIcon == red_agent && name.equals("iron")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(iron_red_agent);
                }
                if (hasIcon == red_agent && name.equals("gem")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gem_red_agent);
                }
                if (hasIcon == red_agent && name.equals("gold")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gold_red_agent);
                }
                if (hasIcon == red_agent && name.equals("workBench")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_agent);
                }
                if (hasIcon == red_agent && name.equals("factory")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_agent);
                }
                if (hasIcon == red_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(red_blue);
                }
                if (hasIcon == red_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(red_yellow);
                }
                if (hasIcon == red_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(red_green);
                }
                if (hasIcon == red_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(red_white);
                }
                if (hasIcon == blue_agent && name.equals("tree")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_blue_agent);
                }
                if (hasIcon == blue_agent && name.equals("grass")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(grass_blue_agent);
                }
                if (hasIcon == blue_agent && name.equals("iron")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(iron_blue_agent);
                }
                if (hasIcon == blue_agent && name.equals("gem")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gem_blue_agent);
                }
                if (hasIcon == blue_agent && name.equals("gold")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gold_blue_agent);
                }
                if (hasIcon == blue_agent && name.equals("workBench")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_agent);
                }
                if (hasIcon == blue_agent && name.equals("factory")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_agent);
                }
                if (hasIcon == blue_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(red_blue);
                }
                if (hasIcon == blue_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(blue_yellow);
                }
                if (hasIcon == blue_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(blue_green);
                }
                if (hasIcon == blue_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(blue_white);
                }
                if (hasIcon == yellow_agent && name.equals("tree")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_yellow_agent);
                }
                if (hasIcon == yellow_agent && name.equals("grass")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(grass_yellow_agent);
                }
                if (hasIcon == yellow_agent && name.equals("iron")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(iron_yellow_agent);
                }
                if (hasIcon == yellow_agent && name.equals("gem")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gem_yellow_agent);
                }
                if (hasIcon == yellow_agent && name.equals("gold")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gold_yellow_agent);
                }
                if (hasIcon == yellow_agent && name.equals("workBench")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_yellow_agent);
                }
                if (hasIcon == yellow_agent && name.equals("factory")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_yellow_agent);
                }
                if (hasIcon == yellow_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(red_yellow);
                }
                if (hasIcon == yellow_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(blue_yellow);
                }
                if (hasIcon == yellow_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(yellow_green);
                }
                if (hasIcon == yellow_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(yellow_white);
                }
                if (hasIcon == green_agent && name.equals("tree")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_green_agent);
                }
                if (hasIcon == green_agent && name.equals("grass")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(grass_green_agent);
                }
                if (hasIcon == green_agent && name.equals("iron")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(iron_green_agent);
                }
                if (hasIcon == green_agent && name.equals("gem")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gem_green_agent);
                }
                if (hasIcon == green_agent && name.equals("gold")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gold_green_agent);
                }
                if (hasIcon == green_agent && name.equals("workBench")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_green_agent);
                }
                if (hasIcon == green_agent && name.equals("factory")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_green_agent);
                }
                if (hasIcon == green_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(red_green);
                }
                if (hasIcon == green_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(blue_green);
                }
                if (hasIcon == green_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(yellow_green);
                }
                if (hasIcon == green_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(green_white);
                }
                if (hasIcon == white_agent && name.equals("tree")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_white_agent);
                }
                if (hasIcon == white_agent && name.equals("grass")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(grass_white_agent);
                }
                if (hasIcon == white_agent && name.equals("iron")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(iron_white_agent);
                }
                if (hasIcon == white_agent && name.equals("gem")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gem_white_agent);
                }
                if (hasIcon == white_agent && name.equals("gold")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(gold_white_agent);
                }
                if (hasIcon == white_agent && name.equals("workBench")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_white_agent);
                }
                if (hasIcon == white_agent && name.equals("factory")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_white_agent);
                }
                if (hasIcon == white_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(red_white);
                }
                if (hasIcon == white_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(blue_white);
                }
                if (hasIcon == white_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(yellow_white);
                }
                if (hasIcon == white_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(green_white);
                }


                // multiple agents with one tree
                if (hasIcon == tree_red_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_red_blue);
                }
                if (hasIcon == tree_red_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_red_yellow);
                }
                if (hasIcon == tree_red_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_red_green);
                }
                if (hasIcon == tree_red_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_red_white);
                }
                if (hasIcon == tree_blue_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_red_blue);
                }
                if (hasIcon == tree_blue_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_blue_yellow);
                }
                if (hasIcon == tree_blue_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_blue_green);
                }
                if (hasIcon == tree_blue_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_blue_white);
                }
                if (hasIcon == tree_yellow_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_red_yellow);
                }
                if (hasIcon == tree_yellow_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_blue_yellow);
                }
                if (hasIcon == tree_yellow_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_yellow_green);
                }
                if (hasIcon == tree_yellow_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(tree_yellow_white);
                }

                // multiple agents in one factory
                if (hasIcon == fac_red_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue);
                }
                if (hasIcon == fac_red_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_yellow);
                }
                if (hasIcon == fac_red_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_green);
                }
                if (hasIcon == fac_red_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_white);
                }
                if (hasIcon == fac_blue_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue);
                }
                if (hasIcon == fac_blue_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_yellow);
                }
                if (hasIcon == fac_blue_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_green);
                }
                if (hasIcon == fac_blue_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_white);
                }
                if (hasIcon == fac_yellow_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_yellow);
                }
                if (hasIcon == fac_yellow_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_yellow);
                }
                if (hasIcon == fac_yellow_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_yellow_green);
                }
                if (hasIcon == fac_yellow_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_yellow_white);
                }
                if (hasIcon == fac_green_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_green);
                }
                if (hasIcon == fac_green_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_green);
                }
                if (hasIcon == fac_green_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_yellow_green);
                }
                if (hasIcon == fac_green_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_green_white);
                }
                if (hasIcon == fac_white_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_white);
                }
                if (hasIcon == fac_white_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_white);
                }
                if (hasIcon == fac_white_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_yellow_white);
                }
                if (hasIcon == fac_white_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_green_white);
                }
                if (hasIcon == fac_red_blue && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow);
                }
                if (hasIcon == fac_red_blue && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_green);
                }
                if (hasIcon == fac_red_blue && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_white);
                }
                if (hasIcon == fac_red_yellow && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow);
                }
                if (hasIcon == fac_red_yellow && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_yellow_green);
                }
                if (hasIcon == fac_red_yellow && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_yellow_white);
                }
                if (hasIcon == fac_red_green && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_green);
                }
                if (hasIcon == fac_red_green && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_yellow_green);
                }
                if (hasIcon == fac_red_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_green_white);
                }
                if (hasIcon == fac_red_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_white);
                }
                if (hasIcon == fac_red_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_yellow_white);
                }
                if (hasIcon == fac_red_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_green_white);
                }
                if (hasIcon == fac_blue_yellow && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow);
                }
                if (hasIcon == fac_blue_yellow && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_yellow_green);
                }
                if (hasIcon == fac_blue_yellow && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_yellow_white);
                }
                if (hasIcon == fac_blue_green && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_green);
                }
                if (hasIcon == fac_blue_green && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_yellow_green);
                }
                if (hasIcon == fac_blue_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_green_white);
                }
                if (hasIcon == fac_blue_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_white);
                }
                if (hasIcon == fac_blue_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_yellow_white);
                }
                if (hasIcon == fac_blue_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_green_white);
                }
                if (hasIcon == fac_yellow_green && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_yellow_green);
                }
                if (hasIcon == fac_yellow_green && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_yellow_green);
                }
                if (hasIcon == fac_yellow_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_yellow_green_white);
                }
                if (hasIcon == fac_yellow_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_yellow_white);
                }
                if (hasIcon == fac_yellow_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_yellow_white);
                }
                if (hasIcon == fac_yellow_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_yellow_green_white);
                }
                if (hasIcon == fac_green_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_green_white);
                }
                if (hasIcon == fac_green_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_green_white);
                }
                if (hasIcon == fac_green_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_yellow_green_white);
                }
                if (hasIcon == fac_red_blue_yellow && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_green);
                }
                if (hasIcon == fac_red_blue_yellow && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_white);
                }
                if (hasIcon == fac_red_blue_green && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_green);
                }
                if (hasIcon == fac_red_blue_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_green_white);
                }
                if (hasIcon == fac_red_blue_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_white);
                }
                if (hasIcon == fac_red_blue_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_green_white);
                }
                if (hasIcon == fac_red_yellow_green && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_green);
                }
                if (hasIcon == fac_red_yellow_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_yellow_green_white);
                }
                if (hasIcon == fac_red_yellow_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_white);
                }
                if (hasIcon == fac_red_yellow_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_green_white);
                }
                if (hasIcon == fac_red_green_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_green_white);
                }
                if (hasIcon == fac_red_green_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_yellow_green_white);
                }
                if (hasIcon == fac_blue_yellow_green && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_green);
                }
                if (hasIcon == fac_blue_yellow_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_yellow_green_white);
                }
                if (hasIcon == fac_blue_yellow_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_white);
                }
                if (hasIcon == fac_blue_yellow_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_yellow_green_white);
                }
                if (hasIcon == fac_blue_green_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_green_white);
                }
                if (hasIcon == fac_blue_green_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_yellow_green_white);
                }
                if (hasIcon == fac_yellow_green_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_yellow_green_white);
                }
                if (hasIcon == fac_yellow_green_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_blue_yellow_green_white);
                }
                if (hasIcon == fac_red_blue_yellow_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_green_white);
                }
                if (hasIcon == fac_red_blue_yellow_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_green_white);
                }
                if (hasIcon == fac_red_blue_green_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_green_white);
                }
                if (hasIcon == fac_red_yellow_green_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_green_white);
                }
                if (hasIcon == fac_blue_yellow_green_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_green_white);
                }


                // multiple agents in one workbench
                if (hasIcon == work_red_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue);
                }
                if (hasIcon == work_red_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_yellow);
                }
                if (hasIcon == work_red_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_green);
                }
                if (hasIcon == work_red_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_white);
                }
                if (hasIcon == work_blue_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue);
                }
                if (hasIcon == work_blue_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_yellow);
                }
                if (hasIcon == work_blue_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_green);
                }
                if (hasIcon == work_blue_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_white);
                }
                if (hasIcon == work_yellow_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_yellow);
                }
                if (hasIcon == work_yellow_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_yellow);
                }
                if (hasIcon == work_yellow_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_yellow_green);
                }
                if (hasIcon == work_yellow_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_yellow_white);
                }
                if (hasIcon == work_green_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_green);
                }
                if (hasIcon == work_green_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_green);
                }
                if (hasIcon == work_green_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_yellow_green);
                }
                if (hasIcon == work_green_agent && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_green_white);
                }
                if (hasIcon == work_white_agent && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_white);
                }
                if (hasIcon == work_white_agent && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_white);
                }
                if (hasIcon == work_white_agent && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_yellow_white);
                }
                if (hasIcon == work_white_agent && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_green_white);
                }
                if (hasIcon == work_red_blue && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow);
                }
                if (hasIcon == work_red_blue && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_green);
                }
                if (hasIcon == work_red_blue && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_white);
                }
                if (hasIcon == work_red_yellow && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow);
                }
                if (hasIcon == work_red_yellow && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_yellow_green);
                }
                if (hasIcon == work_red_yellow && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_yellow_white);
                }
                if (hasIcon == work_red_green && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_green);
                }
                if (hasIcon == work_red_green && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_yellow_green);
                }
                if (hasIcon == work_red_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_green_white);
                }
                if (hasIcon == work_red_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_white);
                }
                if (hasIcon == work_red_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_yellow_white);
                }
                if (hasIcon == work_red_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_green_white);
                }
                if (hasIcon == work_blue_yellow && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow);
                }
                if (hasIcon == work_blue_yellow && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_yellow_green);
                }
                if (hasIcon == work_blue_yellow && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_yellow_white);
                }
                if (hasIcon == work_blue_green && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_green);
                }
                if (hasIcon == work_blue_green && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_yellow_green);
                }
                if (hasIcon == work_blue_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_green_white);
                }
                if (hasIcon == work_blue_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_white);
                }
                if (hasIcon == work_blue_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_yellow_white);
                }
                if (hasIcon == work_blue_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_green_white);
                }
                if (hasIcon == work_yellow_green && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_yellow_green);
                }
                if (hasIcon == work_yellow_green && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_yellow_green);
                }
                if (hasIcon == work_yellow_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_yellow_green_white);
                }
                if (hasIcon == work_yellow_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_yellow_white);
                }
                if (hasIcon == work_yellow_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_yellow_white);
                }
                if (hasIcon == work_yellow_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_yellow_green_white);
                }
                if (hasIcon == work_green_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_green_white);
                }
                if (hasIcon == work_green_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_green_white);
                }
                if (hasIcon == work_green_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_yellow_green_white);
                }
                if (hasIcon == work_red_blue_yellow && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_green);
                }
                if (hasIcon == work_red_blue_yellow && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_white);
                }
                if (hasIcon == work_red_blue_green && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_green);
                }
                if (hasIcon == work_red_blue_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_green_white);
                }
                if (hasIcon == work_red_blue_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_white);
                }
                if (hasIcon == work_red_blue_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_green_white);
                }
                if (hasIcon == work_red_yellow_green && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_green);
                }
                if (hasIcon == work_red_yellow_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_yellow_green_white);
                }
                if (hasIcon == work_red_yellow_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_white);
                }
                if (hasIcon == work_red_yellow_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_green_white);
                }
                if (hasIcon == work_red_green_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_green_white);
                }
                if (hasIcon == work_red_green_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_yellow_green_white);
                }
                if (hasIcon == work_blue_yellow_green && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_green);
                }
                if (hasIcon == work_blue_yellow_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_yellow_green_white);
                }
                if (hasIcon == work_blue_yellow_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_white);
                }
                if (hasIcon == work_blue_yellow_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_yellow_green_white);
                }
                if (hasIcon == work_blue_green_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_green_white);
                }
                if (hasIcon == work_blue_green_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_yellow_green_white);
                }
                if (hasIcon == work_yellow_green_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_yellow_green_white);
                }
                if (hasIcon == work_yellow_green_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_blue_yellow_green_white);
                }
                if (hasIcon == work_red_blue_yellow_green && name.equals("white_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_green_white);
                }
                if (hasIcon == work_red_blue_yellow_white && name.equals("green_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_green_white);
                }
                if (hasIcon == work_red_blue_green_white && name.equals("yellow_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_green_white);
                }
                if (hasIcon == work_red_yellow_green_white && name.equals("blue_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_green_white);
                }
                if (hasIcon == work_blue_yellow_green_white && name.equals("red_agent")) {
                    buttons[xx][yy].setIcon(null);
                    buttons[xx][yy].setIcon(work_red_blue_yellow_green_white);
                }


            }
            // System.out.println("Icon11:" + buttons[xx][yy].getIcon() == null);
        }
    }

    /**
     * Remove images from buttons as needed
     *
     * @param list
     */

    public void removePicture(ArrayList<String> list) {
        for (String listStr : list) {
            int index1 = 0;
            int index2 = 0;
            int index3 = 0;
            for (int k = 0; k < listStr.length(); k++) {
                if (listStr.charAt(k) == '(') {
                    index1 = k;
                }
                if (listStr.charAt(k) == ')') {
                    index2 = k;
                }
                if (listStr.charAt(k) == ',') {
                    index3 = k;
                }
            }
            String name = listStr.substring(0, index1);
            // System.out.println(name);
            int xx = Integer.parseInt(listStr.substring(index1 + 1, index3));
            int yy = Integer.parseInt(listStr.substring(index3 + 1, index2));

            if (name.equals("tree") && buttons[xx][yy].getIcon() != treeIcon) {
                if (buttons[xx][yy].getIcon() == tree_red_agent) {
                    buttons[xx][yy].setIcon(red_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_blue_agent) {
                    buttons[xx][yy].setIcon(blue_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_yellow_agent) {
                    buttons[xx][yy].setIcon(yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_green_agent) {
                    buttons[xx][yy].setIcon(green_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_white_agent) {
                    buttons[xx][yy].setIcon(white_agent);
                }


                if (buttons[xx][yy].getIcon() == tree_red_blue) {
                    buttons[xx][yy].setIcon(red_blue);
                }
                if (buttons[xx][yy].getIcon() == tree_red_yellow) {
                    buttons[xx][yy].setIcon(red_yellow);
                }
                if (buttons[xx][yy].getIcon() == tree_red_green) {
                    buttons[xx][yy].setIcon(red_green);
                }
                if (buttons[xx][yy].getIcon() == tree_red_white) {
                    buttons[xx][yy].setIcon(red_white);
                }
                if (buttons[xx][yy].getIcon() == tree_blue_yellow) {
                    buttons[xx][yy].setIcon(blue_yellow);
                }
                if (buttons[xx][yy].getIcon() == tree_blue_green) {
                    buttons[xx][yy].setIcon(blue_green);
                }
                if (buttons[xx][yy].getIcon() == tree_blue_white) {
                    buttons[xx][yy].setIcon(blue_white);
                }
                if (buttons[xx][yy].getIcon() == tree_yellow_green) {
                    buttons[xx][yy].setIcon(yellow_green);
                }
                if (buttons[xx][yy].getIcon() == tree_yellow_white) {
                    buttons[xx][yy].setIcon(yellow_white);
                }
                if (buttons[xx][yy].getIcon() == tree_green_white) {
                    buttons[xx][yy].setIcon(green_white);
                }

            } else if (name.equals("grass") && buttons[xx][yy].getIcon() != grassIcon) {
                if (buttons[xx][yy].getIcon() == grass_red_agent) {
                    buttons[xx][yy].setIcon(red_agent);
                }
                if (buttons[xx][yy].getIcon() == grass_blue_agent) {
                    buttons[xx][yy].setIcon(blue_agent);
                }
                if (buttons[xx][yy].getIcon() == grass_yellow_agent) {
                    buttons[xx][yy].setIcon(yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == grass_green_agent) {
                    buttons[xx][yy].setIcon(green_agent);
                }
                if (buttons[xx][yy].getIcon() == grass_white_agent) {
                    buttons[xx][yy].setIcon(white_agent);
                }
            } else if (name.equals("iron") && buttons[xx][yy].getIcon() != ironIcon) {
                if (buttons[xx][yy].getIcon() == iron_red_agent) {
                    buttons[xx][yy].setIcon(red_agent);
                }
                if (buttons[xx][yy].getIcon() == iron_blue_agent) {
                    buttons[xx][yy].setIcon(blue_agent);
                }
                if (buttons[xx][yy].getIcon() == iron_yellow_agent) {
                    buttons[xx][yy].setIcon(yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == iron_green_agent) {
                    buttons[xx][yy].setIcon(green_agent);
                }
                if (buttons[xx][yy].getIcon() == iron_white_agent) {
                    buttons[xx][yy].setIcon(white_agent);
                }
            } else if (name.equals("gem") && buttons[xx][yy].getIcon() != gemIcon) {
                if (buttons[xx][yy].getIcon() == gem_red_agent) {
                    buttons[xx][yy].setIcon(red_agent);
                }
                if (buttons[xx][yy].getIcon() == gem_blue_agent) {
                    buttons[xx][yy].setIcon(blue_agent);
                }
                if (buttons[xx][yy].getIcon() == gem_yellow_agent) {
                    buttons[xx][yy].setIcon(yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == gem_green_agent) {
                    buttons[xx][yy].setIcon(green_agent);
                }
                if (buttons[xx][yy].getIcon() == gem_white_agent) {
                    buttons[xx][yy].setIcon(white_agent);
                }
            } else if (name.equals("gold") && buttons[xx][yy].getIcon() != goldIcon) {
                if (buttons[xx][yy].getIcon() == gold_red_agent) {
                    buttons[xx][yy].setIcon(red_agent);
                }
                if (buttons[xx][yy].getIcon() == gold_blue_agent) {
                    buttons[xx][yy].setIcon(blue_agent);
                }
                if (buttons[xx][yy].getIcon() == gold_yellow_agent) {
                    buttons[xx][yy].setIcon(yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == gold_green_agent) {
                    buttons[xx][yy].setIcon(green_agent);
                }
                if (buttons[xx][yy].getIcon() == gold_white_agent) {
                    buttons[xx][yy].setIcon(white_agent);
                }
            } else if (name.equals("red_agent") && buttons[xx][yy].getIcon() != red_agent) {
                if (buttons[xx][yy].getIcon() == tree_red_agent) {
                    buttons[xx][yy].setIcon(treeIcon);
                }
                if (buttons[xx][yy].getIcon() == grass_red_agent) {
                    buttons[xx][yy].setIcon(grassIcon);
                }
                if (buttons[xx][yy].getIcon() == iron_red_agent) {
                    buttons[xx][yy].setIcon(ironIcon);
                }
                if (buttons[xx][yy].getIcon() == gem_red_agent) {
                    buttons[xx][yy].setIcon(gemIcon);
                }
                if (buttons[xx][yy].getIcon() == gold_red_agent) {
                    buttons[xx][yy].setIcon(goldIcon);
                }
                if (buttons[xx][yy].getIcon() == fac_red_agent) {
                    buttons[xx][yy].setIcon(factory);
                }
                if (buttons[xx][yy].getIcon() == work_red_agent) {
                    buttons[xx][yy].setIcon(workbench);
                }
                if (buttons[xx][yy].getIcon() == red_blue) {
                    buttons[xx][yy].setIcon(blue_agent);
                }
                if (buttons[xx][yy].getIcon() == red_yellow) {
                    buttons[xx][yy].setIcon(yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == red_green) {
                    buttons[xx][yy].setIcon(green_agent);
                }
                if (buttons[xx][yy].getIcon() == red_white) {
                    buttons[xx][yy].setIcon(white_agent);
                }


                if (buttons[xx][yy].getIcon() == tree_red_blue) {
                    buttons[xx][yy].setIcon(tree_blue_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_red_yellow) {
                    buttons[xx][yy].setIcon(tree_yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_red_green) {
                    buttons[xx][yy].setIcon(tree_green_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_red_white) {
                    buttons[xx][yy].setIcon(tree_white_agent);
                }

                if (buttons[xx][yy].getIcon() == fac_red_blue) {
                    buttons[xx][yy].setIcon(fac_blue_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_red_yellow) {
                    buttons[xx][yy].setIcon(fac_yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_red_green) {
                    buttons[xx][yy].setIcon(fac_green_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_red_white) {
                    buttons[xx][yy].setIcon(fac_white_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow) {
                    buttons[xx][yy].setIcon(fac_blue_yellow);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_green) {
                    buttons[xx][yy].setIcon(fac_blue_green);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_white) {
                    buttons[xx][yy].setIcon(fac_blue_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_yellow_green) {
                    buttons[xx][yy].setIcon(fac_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == fac_red_yellow_white) {
                    buttons[xx][yy].setIcon(fac_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_green_white) {
                    buttons[xx][yy].setIcon(fac_green_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_green) {
                    buttons[xx][yy].setIcon(fac_blue_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_white) {
                    buttons[xx][yy].setIcon(fac_blue_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_green_white) {
                    buttons[xx][yy].setIcon(fac_blue_green_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_yellow_green_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_blue_yellow_green_white);
                }


                if (buttons[xx][yy].getIcon() == work_red_blue) {
                    buttons[xx][yy].setIcon(work_blue_agent);
                }
                if (buttons[xx][yy].getIcon() == work_red_yellow) {
                    buttons[xx][yy].setIcon(work_yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == work_red_green) {
                    buttons[xx][yy].setIcon(work_green_agent);
                }
                if (buttons[xx][yy].getIcon() == work_red_white) {
                    buttons[xx][yy].setIcon(work_white_agent);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow) {
                    buttons[xx][yy].setIcon(work_blue_yellow);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_green) {
                    buttons[xx][yy].setIcon(work_blue_green);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_white) {
                    buttons[xx][yy].setIcon(work_blue_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_yellow_green) {
                    buttons[xx][yy].setIcon(work_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == work_red_yellow_white) {
                    buttons[xx][yy].setIcon(work_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_green_white) {
                    buttons[xx][yy].setIcon(work_green_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_green) {
                    buttons[xx][yy].setIcon(work_blue_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_white) {
                    buttons[xx][yy].setIcon(work_blue_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_green_white) {
                    buttons[xx][yy].setIcon(work_blue_green_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_yellow_green_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_blue_yellow_green_white);
                }

            } else if (name.equals("blue_agent") && buttons[xx][yy].getIcon() != blue_agent) {
                if (buttons[xx][yy].getIcon() == tree_blue_agent) {
                    buttons[xx][yy].setIcon(treeIcon);
                }
                if (buttons[xx][yy].getIcon() == grass_blue_agent) {
                    buttons[xx][yy].setIcon(grassIcon);
                }
                if (buttons[xx][yy].getIcon() == iron_blue_agent) {
                    buttons[xx][yy].setIcon(ironIcon);
                }
                if (buttons[xx][yy].getIcon() == gem_blue_agent) {
                    buttons[xx][yy].setIcon(gemIcon);
                }
                if (buttons[xx][yy].getIcon() == gold_blue_agent) {
                    buttons[xx][yy].setIcon(goldIcon);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_agent) {
                    buttons[xx][yy].setIcon(factory);
                }
                if (buttons[xx][yy].getIcon() == work_blue_agent) {
                    buttons[xx][yy].setIcon(workbench);
                }
                if (buttons[xx][yy].getIcon() == red_blue) {
                    buttons[xx][yy].setIcon(red_agent);
                }
                if (buttons[xx][yy].getIcon() == blue_yellow) {
                    buttons[xx][yy].setIcon(yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == blue_green) {
                    buttons[xx][yy].setIcon(green_agent);
                }
                if (buttons[xx][yy].getIcon() == blue_white) {
                    buttons[xx][yy].setIcon(white_agent);
                }


                if (buttons[xx][yy].getIcon() == tree_red_blue) {
                    buttons[xx][yy].setIcon(tree_red_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_blue_yellow) {
                    buttons[xx][yy].setIcon(tree_yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_blue_green) {
                    buttons[xx][yy].setIcon(tree_green_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_blue_white) {
                    buttons[xx][yy].setIcon(tree_white_agent);
                }

                if (buttons[xx][yy].getIcon() == fac_red_blue) {
                    buttons[xx][yy].setIcon(fac_red_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_yellow) {
                    buttons[xx][yy].setIcon(fac_yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_green) {
                    buttons[xx][yy].setIcon(fac_green_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_white) {
                    buttons[xx][yy].setIcon(fac_white_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow) {
                    buttons[xx][yy].setIcon(fac_red_yellow);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_green) {
                    buttons[xx][yy].setIcon(fac_red_green);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_white) {
                    buttons[xx][yy].setIcon(fac_red_white);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_yellow_green) {
                    buttons[xx][yy].setIcon(fac_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_yellow_white) {
                    buttons[xx][yy].setIcon(fac_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_green_white) {
                    buttons[xx][yy].setIcon(fac_green_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_green) {
                    buttons[xx][yy].setIcon(fac_red_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_white) {
                    buttons[xx][yy].setIcon(fac_red_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_green_white) {
                    buttons[xx][yy].setIcon(fac_red_green_white);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_yellow_green_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_red_yellow_green_white);
                }


                if (buttons[xx][yy].getIcon() == work_red_blue) {
                    buttons[xx][yy].setIcon(work_red_agent);
                }
                if (buttons[xx][yy].getIcon() == work_blue_yellow) {
                    buttons[xx][yy].setIcon(work_yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == work_blue_green) {
                    buttons[xx][yy].setIcon(work_green_agent);
                }
                if (buttons[xx][yy].getIcon() == work_blue_white) {
                    buttons[xx][yy].setIcon(work_white_agent);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow) {
                    buttons[xx][yy].setIcon(work_red_yellow);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_green) {
                    buttons[xx][yy].setIcon(work_red_green);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_white) {
                    buttons[xx][yy].setIcon(work_red_white);
                }
                if (buttons[xx][yy].getIcon() == work_blue_yellow_green) {
                    buttons[xx][yy].setIcon(work_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == work_blue_yellow_white) {
                    buttons[xx][yy].setIcon(work_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == work_blue_green_white) {
                    buttons[xx][yy].setIcon(work_green_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_green) {
                    buttons[xx][yy].setIcon(work_red_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_white) {
                    buttons[xx][yy].setIcon(work_red_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_green_white) {
                    buttons[xx][yy].setIcon(work_red_green_white);
                }
                if (buttons[xx][yy].getIcon() == work_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_yellow_green_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_red_yellow_green_white);
                }

            } else if (name.equals("yellow_agent") && buttons[xx][yy].getIcon() != yellow_agent) {
                if (buttons[xx][yy].getIcon() == tree_yellow_agent) {
                    buttons[xx][yy].setIcon(treeIcon);
                }
                if (buttons[xx][yy].getIcon() == grass_yellow_agent) {
                    buttons[xx][yy].setIcon(grassIcon);
                }
                if (buttons[xx][yy].getIcon() == iron_yellow_agent) {
                    buttons[xx][yy].setIcon(ironIcon);
                }
                if (buttons[xx][yy].getIcon() == gem_yellow_agent) {
                    buttons[xx][yy].setIcon(gemIcon);
                }
                if (buttons[xx][yy].getIcon() == gold_yellow_agent) {
                    buttons[xx][yy].setIcon(goldIcon);
                }
                if (buttons[xx][yy].getIcon() == fac_yellow_agent) {
                    buttons[xx][yy].setIcon(factory);
                }
                if (buttons[xx][yy].getIcon() == work_yellow_agent) {
                    buttons[xx][yy].setIcon(workbench);
                }
                if (buttons[xx][yy].getIcon() == red_yellow) {
                    buttons[xx][yy].setIcon(red_agent);
                }
                if (buttons[xx][yy].getIcon() == blue_yellow) {
                    buttons[xx][yy].setIcon(blue_agent);
                }
                if (buttons[xx][yy].getIcon() == yellow_green) {
                    buttons[xx][yy].setIcon(green_agent);
                }
                if (buttons[xx][yy].getIcon() == yellow_white) {
                    buttons[xx][yy].setIcon(white_agent);
                }


                if (buttons[xx][yy].getIcon() == tree_red_yellow) {
                    buttons[xx][yy].setIcon(tree_red_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_blue_yellow) {
                    buttons[xx][yy].setIcon(tree_blue_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_yellow_green) {
                    buttons[xx][yy].setIcon(tree_green_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_yellow_white) {
                    buttons[xx][yy].setIcon(tree_white_agent);
                }

                if (buttons[xx][yy].getIcon() == fac_red_yellow) {
                    buttons[xx][yy].setIcon(fac_red_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_yellow) {
                    buttons[xx][yy].setIcon(fac_blue_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_yellow_green) {
                    buttons[xx][yy].setIcon(fac_green_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_yellow_white) {
                    buttons[xx][yy].setIcon(fac_white_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow) {
                    buttons[xx][yy].setIcon(fac_red_blue);
                }
                if (buttons[xx][yy].getIcon() == fac_red_yellow_green) {
                    buttons[xx][yy].setIcon(fac_red_green);
                }
                if (buttons[xx][yy].getIcon() == fac_red_yellow_white) {
                    buttons[xx][yy].setIcon(fac_red_white);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_yellow_green) {
                    buttons[xx][yy].setIcon(fac_blue_green);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_yellow_white) {
                    buttons[xx][yy].setIcon(fac_blue_white);
                }
                if (buttons[xx][yy].getIcon() == fac_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_green_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_green) {
                    buttons[xx][yy].setIcon(fac_red_blue_green);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_white) {
                    buttons[xx][yy].setIcon(fac_red_blue_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_red_green_white);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_blue_green_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_red_blue_green_white);
                }


                if (buttons[xx][yy].getIcon() == work_red_yellow) {
                    buttons[xx][yy].setIcon(work_red_agent);
                }
                if (buttons[xx][yy].getIcon() == work_blue_yellow) {
                    buttons[xx][yy].setIcon(work_blue_agent);
                }
                if (buttons[xx][yy].getIcon() == work_yellow_green) {
                    buttons[xx][yy].setIcon(work_green_agent);
                }
                if (buttons[xx][yy].getIcon() == work_yellow_white) {
                    buttons[xx][yy].setIcon(work_white_agent);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow) {
                    buttons[xx][yy].setIcon(work_red_blue);
                }
                if (buttons[xx][yy].getIcon() == work_red_yellow_green) {
                    buttons[xx][yy].setIcon(work_red_green);
                }
                if (buttons[xx][yy].getIcon() == work_red_yellow_white) {
                    buttons[xx][yy].setIcon(work_red_white);
                }
                if (buttons[xx][yy].getIcon() == work_blue_yellow_green) {
                    buttons[xx][yy].setIcon(work_blue_green);
                }
                if (buttons[xx][yy].getIcon() == work_blue_yellow_white) {
                    buttons[xx][yy].setIcon(work_blue_white);
                }
                if (buttons[xx][yy].getIcon() == work_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_green_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_green) {
                    buttons[xx][yy].setIcon(work_red_blue_green);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_white) {
                    buttons[xx][yy].setIcon(work_red_blue_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_red_green_white);
                }
                if (buttons[xx][yy].getIcon() == work_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_blue_green_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_red_blue_green_white);
                }

            } else if (name.equals("green_agent") && buttons[xx][yy].getIcon() != green_agent) {
                if (buttons[xx][yy].getIcon() == tree_green_agent) {
                    buttons[xx][yy].setIcon(treeIcon);
                }
                if (buttons[xx][yy].getIcon() == grass_green_agent) {
                    buttons[xx][yy].setIcon(grassIcon);
                }
                if (buttons[xx][yy].getIcon() == iron_green_agent) {
                    buttons[xx][yy].setIcon(ironIcon);
                }
                if (buttons[xx][yy].getIcon() == gem_green_agent) {
                    buttons[xx][yy].setIcon(gemIcon);
                }
                if (buttons[xx][yy].getIcon() == gold_green_agent) {
                    buttons[xx][yy].setIcon(goldIcon);
                }
                if (buttons[xx][yy].getIcon() == fac_green_agent) {
                    buttons[xx][yy].setIcon(factory);
                }
                if (buttons[xx][yy].getIcon() == work_green_agent) {
                    buttons[xx][yy].setIcon(workbench);
                }
                if (buttons[xx][yy].getIcon() == red_green) {
                    buttons[xx][yy].setIcon(red_agent);
                }
                if (buttons[xx][yy].getIcon() == blue_green) {
                    buttons[xx][yy].setIcon(blue_agent);
                }
                if (buttons[xx][yy].getIcon() == yellow_green) {
                    buttons[xx][yy].setIcon(yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == green_white) {
                    buttons[xx][yy].setIcon(white_agent);
                }


                if (buttons[xx][yy].getIcon() == tree_red_green) {
                    buttons[xx][yy].setIcon(tree_red_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_blue_green) {
                    buttons[xx][yy].setIcon(tree_blue_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_yellow_green) {
                    buttons[xx][yy].setIcon(tree_yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_green_white) {
                    buttons[xx][yy].setIcon(tree_white_agent);
                }

                if (buttons[xx][yy].getIcon() == fac_red_green) {
                    buttons[xx][yy].setIcon(fac_red_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_green) {
                    buttons[xx][yy].setIcon(fac_blue_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_yellow_green) {
                    buttons[xx][yy].setIcon(fac_yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_green_white) {
                    buttons[xx][yy].setIcon(fac_white_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_green) {
                    buttons[xx][yy].setIcon(fac_red_blue);
                }
                if (buttons[xx][yy].getIcon() == fac_red_yellow_green) {
                    buttons[xx][yy].setIcon(fac_red_yellow);
                }
                if (buttons[xx][yy].getIcon() == fac_red_green_white) {
                    buttons[xx][yy].setIcon(fac_red_white);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_yellow_green) {
                    buttons[xx][yy].setIcon(fac_blue_yellow);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_green_white) {
                    buttons[xx][yy].setIcon(fac_blue_white);
                }
                if (buttons[xx][yy].getIcon() == fac_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_green) {
                    buttons[xx][yy].setIcon(fac_red_blue_yellow);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_green_white) {
                    buttons[xx][yy].setIcon(fac_red_blue_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_red_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_blue_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_white);
                }


                if (buttons[xx][yy].getIcon() == work_red_green) {
                    buttons[xx][yy].setIcon(work_red_agent);
                }
                if (buttons[xx][yy].getIcon() == work_blue_green) {
                    buttons[xx][yy].setIcon(work_blue_agent);
                }
                if (buttons[xx][yy].getIcon() == work_yellow_green) {
                    buttons[xx][yy].setIcon(work_yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == work_green_white) {
                    buttons[xx][yy].setIcon(work_white_agent);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_green) {
                    buttons[xx][yy].setIcon(work_red_blue);
                }
                if (buttons[xx][yy].getIcon() == work_red_yellow_green) {
                    buttons[xx][yy].setIcon(work_red_yellow);
                }
                if (buttons[xx][yy].getIcon() == work_red_green_white) {
                    buttons[xx][yy].setIcon(work_red_white);
                }
                if (buttons[xx][yy].getIcon() == work_blue_yellow_green) {
                    buttons[xx][yy].setIcon(work_blue_yellow);
                }
                if (buttons[xx][yy].getIcon() == work_blue_green_white) {
                    buttons[xx][yy].setIcon(work_blue_white);
                }
                if (buttons[xx][yy].getIcon() == work_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_green) {
                    buttons[xx][yy].setIcon(work_red_blue_yellow);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_green_white) {
                    buttons[xx][yy].setIcon(work_red_blue_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_red_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == work_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_blue_yellow_white);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_red_blue_yellow_white);
                }


            } else if (name.equals("white_agent") && buttons[xx][yy].getIcon() != white_agent) {
                if (buttons[xx][yy].getIcon() == tree_white_agent) {
                    buttons[xx][yy].setIcon(treeIcon);
                }
                if (buttons[xx][yy].getIcon() == grass_white_agent) {
                    buttons[xx][yy].setIcon(grassIcon);
                }
                if (buttons[xx][yy].getIcon() == iron_white_agent) {
                    buttons[xx][yy].setIcon(ironIcon);
                }
                if (buttons[xx][yy].getIcon() == gem_white_agent) {
                    buttons[xx][yy].setIcon(gemIcon);
                }
                if (buttons[xx][yy].getIcon() == gold_white_agent) {
                    buttons[xx][yy].setIcon(goldIcon);
                }
                if (buttons[xx][yy].getIcon() == fac_white_agent) {
                    buttons[xx][yy].setIcon(factory);
                }
                if (buttons[xx][yy].getIcon() == work_white_agent) {
                    buttons[xx][yy].setIcon(workbench);
                }
                if (buttons[xx][yy].getIcon() == red_white) {
                    buttons[xx][yy].setIcon(red_agent);
                }
                if (buttons[xx][yy].getIcon() == blue_white) {
                    buttons[xx][yy].setIcon(blue_agent);
                }
                if (buttons[xx][yy].getIcon() == yellow_white) {
                    buttons[xx][yy].setIcon(yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == green_white) {
                    buttons[xx][yy].setIcon(green_agent);
                }


                if (buttons[xx][yy].getIcon() == tree_red_white) {
                    buttons[xx][yy].setIcon(tree_red_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_blue_white) {
                    buttons[xx][yy].setIcon(tree_blue_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_yellow_white) {
                    buttons[xx][yy].setIcon(tree_yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == tree_green_white) {
                    buttons[xx][yy].setIcon(tree_green_agent);
                }

                if (buttons[xx][yy].getIcon() == fac_red_white) {
                    buttons[xx][yy].setIcon(fac_red_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_white) {
                    buttons[xx][yy].setIcon(fac_blue_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_yellow_white) {
                    buttons[xx][yy].setIcon(fac_yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_green_white) {
                    buttons[xx][yy].setIcon(fac_green_agent);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_white) {
                    buttons[xx][yy].setIcon(fac_red_blue);
                }
                if (buttons[xx][yy].getIcon() == fac_red_yellow_white) {
                    buttons[xx][yy].setIcon(fac_red_yellow);
                }
                if (buttons[xx][yy].getIcon() == fac_red_green_white) {
                    buttons[xx][yy].setIcon(fac_red_green);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_yellow_white) {
                    buttons[xx][yy].setIcon(fac_blue_yellow);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_green_white) {
                    buttons[xx][yy].setIcon(fac_blue_green);
                }
                if (buttons[xx][yy].getIcon() == fac_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_white) {
                    buttons[xx][yy].setIcon(fac_red_blue_yellow);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_green_white) {
                    buttons[xx][yy].setIcon(fac_red_blue_green);
                }
                if (buttons[xx][yy].getIcon() == fac_red_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_red_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == fac_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_blue_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == fac_red_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(fac_red_blue_yellow_green);
                }


                if (buttons[xx][yy].getIcon() == work_red_white) {
                    buttons[xx][yy].setIcon(work_red_agent);
                }
                if (buttons[xx][yy].getIcon() == work_blue_white) {
                    buttons[xx][yy].setIcon(work_blue_agent);
                }
                if (buttons[xx][yy].getIcon() == work_yellow_white) {
                    buttons[xx][yy].setIcon(work_yellow_agent);
                }
                if (buttons[xx][yy].getIcon() == work_green_white) {
                    buttons[xx][yy].setIcon(work_green_agent);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_white) {
                    buttons[xx][yy].setIcon(work_red_blue);
                }
                if (buttons[xx][yy].getIcon() == work_red_yellow_white) {
                    buttons[xx][yy].setIcon(work_red_yellow);
                }
                if (buttons[xx][yy].getIcon() == work_red_green_white) {
                    buttons[xx][yy].setIcon(work_red_green);
                }
                if (buttons[xx][yy].getIcon() == work_blue_yellow_white) {
                    buttons[xx][yy].setIcon(work_blue_yellow);
                }
                if (buttons[xx][yy].getIcon() == work_blue_green_white) {
                    buttons[xx][yy].setIcon(work_blue_green);
                }
                if (buttons[xx][yy].getIcon() == work_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_white) {
                    buttons[xx][yy].setIcon(work_red_blue_yellow);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_green_white) {
                    buttons[xx][yy].setIcon(work_red_blue_green);
                }
                if (buttons[xx][yy].getIcon() == work_red_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_red_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == work_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_blue_yellow_green);
                }
                if (buttons[xx][yy].getIcon() == work_red_blue_yellow_green_white) {
                    buttons[xx][yy].setIcon(work_red_blue_yellow_green);
                }

            } else {
                buttons[xx][yy].setIcon(null);
            }
        }
    }

    /**
     * Initialize warning messages
     */

    private void initializeNotification() {
        notificationLabel = new JLabel(" ");
        add(notificationLabel);
        notificationTimer = new Timer(3000, (ActionEvent e) -> notificationLabel.setText(" "));
        notificationTimer.setRepeats(false);
    }

    /**
     * Display the menu after right-clicking button
     *
     * @param row
     * @param col
     * @param x
     * @param y
     */

    private void showPopupMenu(int row, int col, int x, int y) {
        JPopupMenu popupMenu = new JPopupMenu();

        JMenu addItem = new JMenu("Add item");

        JMenuItem addblueagent = new JMenuItem("Add blue-agent");
        addblueagent.addActionListener((e) -> mouseListener.addObject(row, col, blue_agent));
        addItem.add(addblueagent);

        JMenuItem addgreenagent = new JMenuItem("Add green-agent");
        addgreenagent.addActionListener((e) -> mouseListener.addObject(row, col, green_agent));
        addItem.add(addgreenagent);

        JMenuItem addredagent = new JMenuItem("Add red-agent");
        addredagent.addActionListener((e) -> mouseListener.addObject(row, col, red_agent));
        addItem.add(addredagent);

        JMenuItem addwhiteagent = new JMenuItem("Add white-agent");
        addwhiteagent.addActionListener((e) -> mouseListener.addObject(row, col, white_agent));
        addItem.add(addwhiteagent);

        JMenuItem addyellowagent = new JMenuItem("Add yellow-agent");
        addyellowagent.addActionListener((e) -> mouseListener.addObject(row, col, yellow_agent));
        addItem.add(addyellowagent);

        JMenuItem addGemItem = new JMenuItem("Add gem");
        addGemItem.addActionListener((ActionEvent e) -> mouseListener.addObject(row, col, gemIcon));
        addItem.add(addGemItem);

        JMenuItem addGoldItem = new JMenuItem("Add gold");
        addGoldItem.addActionListener((ActionEvent e) -> mouseListener.addObject(row, col, goldIcon));
        addItem.add(addGoldItem);

        JMenuItem addIronItem = new JMenuItem("Add iron");
        addIronItem.addActionListener((ActionEvent e) -> mouseListener.addObject(row, col, ironIcon));
        addItem.add(addIronItem);

        JMenuItem addTreeItem = new JMenuItem("Add tree");
        addTreeItem.addActionListener((ActionEvent e) -> mouseListener.addObject(row, col, treeIcon));
        addItem.add(addTreeItem);

        JMenuItem addGrassItem = new JMenuItem("Add grass");
        addGrassItem.addActionListener((ActionEvent e) -> mouseListener.addObject(row, col, grassIcon));
        addItem.add(addGrassItem);

        JMenuItem addfactory = new JMenuItem("Add factory");
        addfactory.addActionListener((ActionEvent e) -> mouseListener.addObject(row, col, factory));
        addItem.add(addfactory);

        JMenuItem addworkbench = new JMenuItem("Add workbench");
        addworkbench.addActionListener((ActionEvent e) -> mouseListener.addObject(row, col, workbench));
        addItem.add(addworkbench);

        popupMenu.add(addItem);

        JMenuItem deleteItem = new JMenuItem("Delete item");
        deleteItem.addActionListener((ActionEvent e) -> mouseListener.deleteObject(row, col));
        popupMenu.add(deleteItem);

        popupMenu.show(buttons[row][col], x, y);
    }

    /*
     * Display the menu after the left-click button
     */

    private void showPopupMenu1(int row, int col, int x, int y) {
        int i = 0;
        Icon exa = buttons[row][col].getIcon();

        if (buttons[row][col].getIcon() != null) {
            if (buttons[row][col].getIcon().equals(blue_agent) || buttons[row][col].getIcon().equals(green_agent) || buttons[row][col].getIcon().equals(red_agent) || buttons[row][col].getIcon().equals(white_agent) || buttons[row][col].getIcon().equals(yellow_agent)) {
                i = 1;
            }
            if (exa == tree_red_agent || exa == iron_red_agent || exa == gold_red_agent || exa == gem_red_agent || exa == grass_red_agent || exa == fac_red_agent || exa == work_red_agent) {
                i = 1;
            }
            if (exa == tree_blue_agent || exa == iron_blue_agent || exa == gold_blue_agent || exa == gem_blue_agent || exa == grass_blue_agent || exa == fac_blue_agent || exa == work_blue_agent) {
                i = 1;
            }
            if (exa == tree_yellow_agent || exa == iron_yellow_agent || exa == gold_yellow_agent || exa == gem_yellow_agent || exa == grass_yellow_agent || exa == fac_yellow_agent || exa == work_yellow_agent) {
                i = 1;
            }
            if (exa == tree_green_agent || exa == iron_green_agent || exa == gold_green_agent || exa == gem_green_agent || exa == grass_green_agent || exa == fac_green_agent || exa == work_green_agent) {
                i = 1;
            }
            if (exa == tree_white_agent || exa == iron_white_agent || exa == gold_white_agent || exa == gem_white_agent || exa == grass_white_agent || exa == fac_white_agent || exa == work_white_agent) {
                i = 1;
            }
        }

        JPopupMenu popupMenu1 = new JPopupMenu();

        if (i == 1) {
            JMenu addGoal = new JMenu("Add goal");

            JMenuItem sticks = new JMenuItem("Make wooden sticks");
            JMenuItem boards = new JMenuItem("Make wooden boards");
            JMenuItem iron_axe = new JMenuItem("Make an iron axe");
            JMenuItem golden_axe = new JMenuItem("Make a golden axe");
            JMenuItem gem_axe = new JMenuItem("Make a gem axe");
            JMenuItem bed = new JMenuItem("Make a bed");
            JMenuItem bridge = new JMenuItem("Make a bridge");
            JMenuItem cloth = new JMenuItem("Make a cloth");
            addGoal.add(sticks);
            addGoal.add(boards);
            addGoal.add(iron_axe);
            addGoal.add(golden_axe);
            addGoal.add(gem_axe);
            addGoal.add(bed);
            addGoal.add(bridge);
            addGoal.add(cloth);

            JMenuItem deleteGoal = new JMenuItem("Delete goal");

            JMenuItem senserange = new JMenuItem("Set sense range");

            JMenu agentType = new JMenu("choose agent type");
            JMenuItem fifoType = new JMenuItem("FIFO");
            JMenuItem rrType = new JMenuItem("RR");
            agentType.add(fifoType);
            agentType.add(rrType);


            if (ifFindAgent == 0) {
                popupMenu1.add(senserange);
                popupMenu1.add(agentType);
                popupMenu1.add(addGoal);
                popupMenu1.add(deleteGoal);
            }

            deleteGoal.addActionListener((e) -> {
                if (buttons[row][col].getIcon().equals(red_agent) || exa == tree_red_agent || exa == iron_red_agent || exa == gold_red_agent || exa == gem_red_agent || exa == grass_red_agent || exa == fac_red_agent || exa == work_red_agent) {
                    if (input.contains("red_agent")) {
                        int idxName = input.indexOf("red_agent");
                        for (int k = idxName; k < input.length(); k++) {
                            if (input.charAt(k) == ';') {
                                String ff = input.substring(0, idxName);
                                String bb = input.substring(k + 1);
                                input = ff + bb;
                                // System.out.println("input:" + input);
                                break;
                            }
                            if (k == input.length() - 1) {
                                input = "";
                            }
                        }

                    }
                }
                if (buttons[row][col].getIcon().equals(blue_agent) || exa == tree_blue_agent || exa == iron_blue_agent || exa == gold_blue_agent || exa == gem_blue_agent || exa == grass_blue_agent || exa == fac_blue_agent || exa == work_blue_agent) {
                    if (input.contains("blue_agent")) {
                        int idxName = input.indexOf("blue_agent");
                        for (int k = idxName; k < input.length(); k++) {
                            if (input.charAt(k) == ';') {
                                String ff = input.substring(0, idxName);
                                String bb = input.substring(k + 1);
                                input = ff + bb;
                                // System.out.println("input:" + input);
                                break;
                            }
                            if (k == input.length() - 1) {
                                input = "";
                            }
                        }

                    }
                }
                if (buttons[row][col].getIcon().equals(yellow_agent) || exa == tree_yellow_agent || exa == iron_yellow_agent || exa == gold_yellow_agent || exa == gem_yellow_agent || exa == grass_yellow_agent || exa == fac_yellow_agent || exa == work_yellow_agent) {
                    if (input.contains("yellow_agent")) {
                        int idxName = input.indexOf("yellow_agent");
                        for (int k = idxName; k < input.length(); k++) {
                            if (input.charAt(k) == ';') {
                                String ff = input.substring(0, idxName);
                                String bb = input.substring(k + 1);
                                input = ff + bb;
                                // System.out.println("input:" + input);
                                break;
                            }
                            if (k == input.length() - 1) {
                                input = "";
                            }
                        }

                    }
                }
                if (buttons[row][col].getIcon().equals(green_agent) || exa == tree_green_agent || exa == iron_green_agent || exa == gold_green_agent || exa == gem_green_agent || exa == grass_green_agent || exa == fac_green_agent || exa == work_green_agent) {
                    if (input.contains("green_agent")) {
                        int idxName = input.indexOf("green_agent");
                        for (int k = idxName; k < input.length(); k++) {
                            if (input.charAt(k) == ';') {
                                String ff = input.substring(0, idxName);
                                String bb = input.substring(k + 1);
                                input = ff + bb;
                                // System.out.println("input:" + input);
                                break;
                            }
                            if (k == input.length() - 1) {
                                input = "";
                            }
                        }

                    }
                }
                if (buttons[row][col].getIcon().equals(white_agent) || exa == tree_white_agent || exa == iron_white_agent || exa == gold_white_agent || exa == gem_white_agent || exa == grass_white_agent || exa == fac_white_agent || exa == work_white_agent) {
                    if (input.contains("white_agent")) {
                        int idxName = input.indexOf("white_agent");
                        for (int k = idxName; k < input.length(); k++) {
                            if (input.charAt(k) == ';') {
                                String ff = input.substring(0, idxName);
                                String bb = input.substring(k + 1);
                                input = ff + bb;
                                // System.out.println("input:" + input);
                                break;
                            }
                            if (k == input.length() - 1) {
                                input = "";
                            }
                        }

                    }
                }
                if (input.equals("")) addinput = 0;
                // System.out.println("input after delete:" + input);
            });

            fifoType.addActionListener((e) -> {
                if (buttons[row][col].getIcon().equals(red_agent) || exa == tree_red_agent || exa == iron_red_agent || exa == gold_red_agent || exa == gem_red_agent || exa == grass_red_agent || exa == fac_red_agent || exa == work_red_agent) {
                    redType = "FIFO";
                    if (setRed == 1 && input.contains("red_agent-RR")) {
                        input = input.replace("red_agent-RR", "red_agent-FIFO");
                        // System.out.println("new input:" + input);
                    }
                    setRed = 1;
                }
                if (buttons[row][col].getIcon().equals(blue_agent) || exa == tree_blue_agent || exa == iron_blue_agent || exa == gold_blue_agent || exa == gem_blue_agent || exa == grass_blue_agent || exa == fac_blue_agent || exa == work_blue_agent) {
                    blueType = "FIFO";
                    if (setBlue == 1 && input.contains("blue_agent-RR")) {
                        input = input.replace("blue_agent-RR", "blue_agent-FIFO");
                        // System.out.println("new input:" + input);
                    }
                    setBlue = 1;
                }
                if (buttons[row][col].getIcon().equals(yellow_agent) || exa == tree_yellow_agent || exa == iron_yellow_agent || exa == gold_yellow_agent || exa == gem_yellow_agent || exa == grass_yellow_agent || exa == fac_yellow_agent || exa == work_yellow_agent) {
                    yellowType = "FIFO";
                    if (setYellow == 1 && input.contains("yellow_agent-RR")) {
                        input = input.replace("yellow_agent-RR", "yellow_agent-FIFO");
                        // System.out.println("new input:" + input);
                    }
                    setYellow = 1;
                }
                if (buttons[row][col].getIcon().equals(green_agent) || exa == tree_green_agent || exa == iron_green_agent || exa == gold_green_agent || exa == gem_green_agent || exa == grass_green_agent || exa == fac_green_agent || exa == work_green_agent) {
                    greenType = "FIFO";
                    if (setGreen == 1 && input.contains("green_agent-RR")) {
                        input = input.replace("green_agent-RR", "green_agent-FIFO");
                        // System.out.println("new input:" + input);
                    }
                    setGreen = 1;
                }
                if (buttons[row][col].getIcon().equals(white_agent) || exa == tree_white_agent || exa == iron_white_agent || exa == gold_white_agent || exa == gem_white_agent || exa == grass_white_agent || exa == fac_white_agent || exa == work_white_agent) {
                    whiteType = "FIFO";
                    if (setWhite == 1 && input.contains("white_agent-RR")) {
                        input = input.replace("white_agent-RR", "white_agent-FIFO");
                        // System.out.println("new input:" + input);
                    }
                    setWhite = 1;
                }
            });
            rrType.addActionListener((e) -> {
                if (buttons[row][col].getIcon().equals(red_agent) || exa == tree_red_agent || exa == iron_red_agent || exa == gold_red_agent || exa == gem_red_agent || exa == grass_red_agent || exa == fac_red_agent || exa == work_red_agent) {
                    redType = "RR";
                    if (setRed == 1 && input.contains("red_agent-FIFO")) {
                        input = input.replace("red_agent-FIFO", "red_agent-RR");
                        // System.out.println("new input:" + input);
                    }
                    setRed = 1;
                }
                if (buttons[row][col].getIcon().equals(blue_agent) || exa == tree_blue_agent || exa == iron_blue_agent || exa == gold_blue_agent || exa == gem_blue_agent || exa == grass_blue_agent || exa == fac_blue_agent || exa == work_blue_agent) {
                    blueType = "RR";
                    if (setBlue == 1 && input.contains("blue_agent-FIFO")) {
                        input = input.replace("blue_agent-FIFO", "blue_agent-RR");
                        // System.out.println("new input:" + input);
                    }
                    setBlue = 1;
                }
                if (buttons[row][col].getIcon().equals(yellow_agent) || exa == tree_yellow_agent || exa == iron_yellow_agent || exa == gold_yellow_agent || exa == gem_yellow_agent || exa == grass_yellow_agent || exa == fac_yellow_agent || exa == work_yellow_agent) {
                    yellowType = "RR";
                    if (setYellow == 1 && input.contains("yellow_agent-FIFO")) {
                        input = input.replace("yellow_agent-FIFO", "yellow_agent-RR");
                        // System.out.println("new input:" + input);
                    }
                    setYellow = 1;
                }
                if (buttons[row][col].getIcon().equals(green_agent) || exa == tree_green_agent || exa == iron_green_agent || exa == gold_green_agent || exa == gem_green_agent || exa == grass_green_agent || exa == fac_green_agent || exa == work_green_agent) {
                    greenType = "RR";
                    if (setGreen == 1 && input.contains("green_agent-FIFO")) {
                        input = input.replace("green_agent-FIFO", "green_agent-RR");
                        // System.out.println("new input:" + input);
                    }
                    setGreen = 1;
                }
                if (buttons[row][col].getIcon().equals(white_agent) || exa == tree_white_agent || exa == iron_white_agent || exa == gold_white_agent || exa == gem_white_agent || exa == grass_white_agent || exa == fac_white_agent || exa == work_white_agent) {
                    whiteType = "RR";
                    if (setWhite == 1 && input.contains("white_agent-FIFO")) {
                        input = input.replace("white_agent-FIFO", "white_agent-RR");
                        // System.out.println("new input:" + input);
                    }
                    setWhite = 1;
                }
            });

            popupMenu1.show(buttons[row][col], x, y);

            String agentName = "";
            String sense = "";
            if (buttons[row][col].getIcon().equals(blue_agent) || exa == tree_blue_agent || exa == iron_blue_agent || exa == gold_blue_agent || exa == gem_blue_agent || exa == grass_blue_agent || exa == fac_blue_agent || exa == work_blue_agent) {
                agentName = "blue_agent";
                sense = senseblue;
            }
            if (buttons[row][col].getIcon().equals(red_agent) || exa == tree_red_agent || exa == iron_red_agent || exa == gold_red_agent || exa == gem_red_agent || exa == grass_red_agent || exa == fac_red_agent || exa == work_red_agent) {
                agentName = "red_agent";
                sense = sensered;
            }
            if (buttons[row][col].getIcon().equals(yellow_agent) || exa == tree_yellow_agent || exa == iron_yellow_agent || exa == gold_yellow_agent || exa == gem_yellow_agent || exa == grass_yellow_agent || exa == fac_yellow_agent || exa == work_yellow_agent) {
                agentName = "yellow_agent";
                sense = senseyellow;
            }
            if (buttons[row][col].getIcon().equals(green_agent) || exa == tree_green_agent || exa == iron_green_agent || exa == gold_green_agent || exa == gem_green_agent || exa == grass_green_agent || exa == fac_green_agent || exa == work_green_agent) {
                agentName = "green_agent";
                sense = sensegreen;
            }
            if (buttons[row][col].getIcon().equals(white_agent) || exa == tree_white_agent || exa == iron_white_agent || exa == gold_white_agent || exa == gem_white_agent || exa == grass_white_agent || exa == fac_white_agent || exa == work_white_agent) {
                agentName = "white_agent";
                sense = sensewhite;
            }

            String finalAgentName = agentName;
            String finalSense = sense;

            if (finalAgentName.equals("red_agent")) {
                sticks.addActionListener((e1) -> mouseListener.addInput(finalAgentName, redType, finalSense, "Make wooden sticks"));
                boards.addActionListener((e1) -> mouseListener.addInput(finalAgentName, redType, finalSense, "Make wooden boards"));
                iron_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, redType, finalSense, "Make an iron axe"));
                golden_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, redType, finalSense, "Make a golden axe"));
                gem_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, redType, finalSense, "Make a gem axe"));
                bed.addActionListener((e1) -> mouseListener.addInput(finalAgentName, redType, finalSense, "Make a bed"));
                bridge.addActionListener((e1) -> mouseListener.addInput(finalAgentName, redType, finalSense, "Make a bridge"));
                cloth.addActionListener((e1) -> mouseListener.addInput(finalAgentName, redType, finalSense, "Make a cloth"));
            }
            if (finalAgentName.equals("blue_agent")) {
                sticks.addActionListener((e1) -> mouseListener.addInput(finalAgentName, blueType, finalSense, "Make wooden sticks"));
                boards.addActionListener((e1) -> mouseListener.addInput(finalAgentName, blueType, finalSense, "Make wooden boards"));
                iron_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, blueType, finalSense, "Make an iron axe"));
                golden_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, blueType, finalSense, "Make a golden axe"));
                gem_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, blueType, finalSense, "Make a gem axe"));
                bed.addActionListener((e1) -> mouseListener.addInput(finalAgentName, blueType, finalSense, "Make a bed"));
                bridge.addActionListener((e1) -> mouseListener.addInput(finalAgentName, blueType, finalSense, "Make a bridge"));
                cloth.addActionListener((e1) -> mouseListener.addInput(finalAgentName, blueType, finalSense, "Make a cloth"));
            }
            if (finalAgentName.equals("yellow_agent")) {
                sticks.addActionListener((e1) -> mouseListener.addInput(finalAgentName, yellowType, finalSense, "Make wooden sticks"));
                boards.addActionListener((e1) -> mouseListener.addInput(finalAgentName, yellowType, finalSense, "Make wooden boards"));
                iron_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, yellowType, finalSense, "Make an iron axe"));
                golden_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, yellowType, finalSense, "Make a golden axe"));
                gem_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, yellowType, finalSense, "Make a gem axe"));
                bed.addActionListener((e1) -> mouseListener.addInput(finalAgentName, yellowType, finalSense, "Make a bed"));
                bridge.addActionListener((e1) -> mouseListener.addInput(finalAgentName, yellowType, finalSense, "Make a bridge"));
                cloth.addActionListener((e1) -> mouseListener.addInput(finalAgentName, yellowType, finalSense, "Make a cloth"));
            }
            if (finalAgentName.equals("green_agent")) {
                sticks.addActionListener((e1) -> mouseListener.addInput(finalAgentName, greenType, finalSense, "Make wooden sticks"));
                boards.addActionListener((e1) -> mouseListener.addInput(finalAgentName, greenType, finalSense, "Make wooden boards"));
                iron_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, greenType, finalSense, "Make an iron axe"));
                golden_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, greenType, finalSense, "Make a golden axe"));
                gem_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, greenType, finalSense, "Make a gem axe"));
                bed.addActionListener((e1) -> mouseListener.addInput(finalAgentName, greenType, finalSense, "Make a bed"));
                bridge.addActionListener((e1) -> mouseListener.addInput(finalAgentName, greenType, finalSense, "Make a bridge"));
                cloth.addActionListener((e1) -> mouseListener.addInput(finalAgentName, greenType, finalSense, "Make a cloth"));
            }
            if (finalAgentName.equals("white_agent")) {
                sticks.addActionListener((e1) -> mouseListener.addInput(finalAgentName, whiteType, finalSense, "Make wooden sticks"));
                boards.addActionListener((e1) -> mouseListener.addInput(finalAgentName, whiteType, finalSense, "Make wooden boards"));
                iron_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, whiteType, finalSense, "Make an iron axe"));
                golden_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, whiteType, finalSense, "Make a golden axe"));
                gem_axe.addActionListener((e1) -> mouseListener.addInput(finalAgentName, whiteType, finalSense, "Make a gem axe"));
                bed.addActionListener((e1) -> mouseListener.addInput(finalAgentName, whiteType, finalSense, "Make a bed"));
                bridge.addActionListener((e1) -> mouseListener.addInput(finalAgentName, whiteType, finalSense, "Make a bridge"));
                cloth.addActionListener((e1) -> mouseListener.addInput(finalAgentName, whiteType, finalSense, "Make a cloth"));
            }

            senserange.addActionListener((e) -> {
                String senseTemp;
                if (buttons[row][col].getIcon().equals(red_agent) || exa == tree_red_agent || exa == iron_red_agent || exa == gold_red_agent || exa == gem_red_agent || exa == grass_red_agent || exa == fac_red_agent || exa == work_red_agent) {
                    if (redRange == 1 && input.contains("red_agent")) {
                        String replace = "red_agent-" + redType + "=" + sensered;
                        senseTemp = JOptionPane.showInputDialog(this, "Please enter the sense range (a positive integer):");
                        String newReplace = "red_agent-" + redType + "=" + senseTemp;
                        input = input.replace(replace, newReplace);
                        // System.out.println("new sense input" + input);
                        sensered = senseTemp;
                    }
                    if (redRange == 0)
                        sensered = JOptionPane.showInputDialog(this, "Please enter the sense range (a positive integer):");
                    redRange = 1;
                }
                if (buttons[row][col].getIcon().equals(blue_agent) || exa == tree_blue_agent || exa == iron_blue_agent || exa == gold_blue_agent || exa == gem_blue_agent || exa == grass_blue_agent || exa == fac_blue_agent || exa == work_blue_agent) {
                    if (blueRange == 1 && input.contains("blue_agent")) {
                        String replace = "blue_agent-" + blueType + "=" + senseblue;
                        senseTemp = JOptionPane.showInputDialog(this, "Please enter the sense range (a positive integer):");
                        String newReplace = "blue_agent-" + blueType + "=" + senseTemp;
                        input = input.replace(replace, newReplace);
                        // System.out.println("new sense input" + input);
                        senseblue = senseTemp;
                    }
                    if (blueRange == 0)
                        senseblue = JOptionPane.showInputDialog(this, "Please enter the sense range (a positive integer):");
                    blueRange = 1;
                }
                if (buttons[row][col].getIcon().equals(yellow_agent) || exa == tree_yellow_agent || exa == iron_yellow_agent || exa == gold_yellow_agent || exa == gem_yellow_agent || exa == grass_yellow_agent || exa == fac_yellow_agent || exa == work_yellow_agent) {
                    if (yellowRange == 1 && input.contains("yellow_agent")) {
                        String replace = "yellow_agent-" + yellowType + "=" + senseyellow;
                        senseTemp = JOptionPane.showInputDialog(this, "Please enter the sense range (a positive integer):");
                        String newReplace = "yellow_agent-" + yellowType + "=" + senseTemp;
                        input = input.replace(replace, newReplace);
                        // System.out.println("new sense input" + input);
                        senseyellow = senseTemp;
                    }
                    if (yellowRange == 0)
                        senseyellow = JOptionPane.showInputDialog(this, "Please enter the sense range (a positive integer):");
                    yellowRange = 1;
                }
                if (buttons[row][col].getIcon().equals(green_agent) || exa == tree_green_agent || exa == iron_green_agent || exa == gold_green_agent || exa == gem_green_agent || exa == grass_green_agent || exa == fac_green_agent || exa == work_green_agent) {
                    if (greenRange == 1 && input.contains("green_agent")) {
                        String replace = "green_agent-" + greenType + "=" + sensegreen;
                        senseTemp = JOptionPane.showInputDialog(this, "Please enter the sense range (a positive integer):");
                        String newReplace = "green_agent-" + greenType + "=" + senseTemp;
                        input = input.replace(replace, newReplace);
                        // System.out.println("new sense input" + input);
                        sensegreen = senseTemp;
                    }
                    if (greenRange == 0)
                        sensegreen = JOptionPane.showInputDialog(this, "Please enter the sense range (a positive integer):");
                    greenRange = 1;
                }
                if (buttons[row][col].getIcon().equals(white_agent) || exa == tree_white_agent || exa == iron_white_agent || exa == gold_white_agent || exa == gem_white_agent || exa == grass_white_agent || exa == fac_white_agent || exa == work_white_agent) {
                    if (whiteRange == 1 && input.contains("white_agent")) {
                        String replace = "white_agent-" + whiteType + "=" + sensewhite;
                        senseTemp = JOptionPane.showInputDialog(this, "Please enter the sense range (a positive integer):");
                        String newReplace = "white_agent-" + whiteType + "=" + senseTemp;
                        input = input.replace(replace, newReplace);
                        // System.out.println("new sense input" + input);
                        sensewhite = senseTemp;
                    }
                    if (whiteRange == 0)
                        sensewhite = JOptionPane.showInputDialog(this, "Please enter the sense range (a positive integer):");
                    whiteRange = 1;
                }
            });

        }
    }

    /**
     * Display the belief of the agent
     *
     * @return
     */

    public String showBelief() {
        beliefLabel = "";
        int firstLine = 0;
        StringBuilder beliefBuilder = new StringBuilder();
        for (Agent agent : env.agents) {
            if (firstLine == 1) {
                beliefBuilder.append("<br>");
            }
            beliefBuilder.append(agent.getName()).append(":");
            String agentBelief = agent.getBeliefBase().toString();
            if (agentBelief != null) {
                if (agentBelief.contains("wood")) beliefBuilder.append("wood;");
                if (agentBelief.contains("iron axe")) beliefBuilder.append("iron axe;");
                if (agentBelief.contains("golden axe")) beliefBuilder.append("golden axe;");
                if (agentBelief.contains("gem axe")) beliefBuilder.append("gem axe;");
                if (agentBelief.contains("bed")) beliefBuilder.append("bed;");
                if (agentBelief.contains("bridge")) beliefBuilder.append("bridge;");
                if (agentBelief.contains("cloth")) beliefBuilder.append("cloth;");
            }
            firstLine = 1;
        }
        beliefLabel = beliefBuilder.toString();
        return beliefLabel;
    }

    /**
     * Display the goal of the agent
     *
     * @return
     */

    public String showGoal() {
        goalLabel = "";
        int firstLine = 0;
        StringBuilder goalBuilder = new StringBuilder();
        for (Agent agent : env.agents) {
            if (firstLine == 1) {
                goalBuilder.append("<br>");
            }
            goalBuilder.append(agent.getName()).append(":");
            String agentGoal = agent.getGoalsInfo();
            if (agentGoal.contains("stick")) goalBuilder.append("stick;");
            if (agentGoal.contains("board")) goalBuilder.append("board;");
            if (agentGoal.contains("iron axe")) goalBuilder.append("iron axe;");
            if (agentGoal.contains("golden axe")) goalBuilder.append("golden axe;");
            if (agentGoal.contains("gem axe")) goalBuilder.append("gem axe;");
            if (agentGoal.contains("bed")) goalBuilder.append("bed;");
            if (agentGoal.contains("bridge")) goalBuilder.append("bridge;");
            if (agentGoal.contains("cloth")) goalBuilder.append("cloth;");
            firstLine = 1;
        }
        goalLabel = goalBuilder.toString();
        return goalLabel;
    }

    /**
     * Overwrite mouselistener
     */

    private class ObjectEditorButtonMouseListener extends MouseAdapter {
        private final int row;
        private final int col;

        public ObjectEditorButtonMouseListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void mouseClicked(MouseEvent e) {
            if (SwingUtilities.isRightMouseButton(e)) {
                showPopupMenu(row, col, e.getX(), e.getY());
            }
            if (SwingUtilities.isLeftMouseButton(e)) {
                showPopupMenu1(row, col, e.getX(), e.getY());
            }
        }
    }

    /**
     * Overwrite mouselistener
     */

    private class ObjectEditorMouseListener extends MouseAdapter {
        public void addInput(String agentName, String type, String sense, String goal) {
            if (!input.contains(agentName)) {        // the first goal of this agent
                if (addinput != 0) {
                    input = input + ";";
                }
                input = input + agentName + "-" + type + "=" + sense + " ";
                // System.out.println("进了！");

                if (Objects.equals(goal, "Make wooden sticks")) {
                    input = input + "stick";
                }
                if (Objects.equals(goal, "Make wooden boards")) {
                    input = input + "board";
                }
                if (Objects.equals(goal, "Make an iron axe")) {
                    input = input + "iron axe";
                }
                if (Objects.equals(goal, "Make a golden axe")) {
                    input = input + "golden axe";
                }
                if (Objects.equals(goal, "Make a gem axe")) {
                    input = input + "gem axe";
                }
                if (Objects.equals(goal, "Make a bed")) {
                    input = input + "bed";
                }
                if (Objects.equals(goal, "Make a bridge")) {
                    input = input + "bridge";
                }
                if (Objects.equals(goal, "Make a cloth")) {
                    input = input + "cloth";
                }
            } else {        // the agent has more than one goal
                String insert = "";
                if (Objects.equals(goal, "Make wooden sticks")) {
                    insert = ",stick";
                }
                if (Objects.equals(goal, "Make wooden boards")) {
                    insert = ",board";
                }
                if (Objects.equals(goal, "Make an iron axe")) {
                    insert = ",iron axe";
                }
                if (Objects.equals(goal, "Make a golden axe")) {
                    insert = ",stick";
                }
                if (Objects.equals(goal, "Make a gem axe")) {
                    insert = ",gem axe";
                }
                if (Objects.equals(goal, "Make a bed")) {
                    insert = ",bed";
                }
                if (Objects.equals(goal, "Make a bridge")) {
                    insert = ",bridge";
                }
                if (Objects.equals(goal, "Make a cloth")) {
                    insert = ",cloth";
                }

                if (input.contains(";")) {
                    int indexName = input.indexOf(agentName);
                    int index1 = -1;
                    for (int i = indexName; i < input.length(); i++) {
                        if (input.charAt(i) == ';') {
                            index1 = i;         // index1 is the index of the first ';' after this agent
                            break;
                        }
                    }
                    if (index1 == -1) {
                        input = input + insert;
                    } else {
                        String stringOfInput = input.substring(indexName, index1 - 1);

                        String substringAfter = input.substring(indexName + stringOfInput.length() + 1);
                        String substringBefore = input.substring(0, indexName + stringOfInput.length() + 1);
                        input = substringBefore + insert + substringAfter;
                    }
                } else {
                    input = input + insert;
                }
            }
            addinput = 1;
            // System.out.println("加上后的input：" + input);
        }

        public void addObject(int row, int col, ImageIcon icon) {
            int a = 0;
            int i;
            int j;
            if (icon.equals(blue_agent) || icon.equals(green_agent) || icon.equals(red_agent) || icon.equals(white_agent) || icon.equals(yellow_agent)) {
                for (i = 0; i < rows - 2; i++) {
                    for (j = 0; j < cols; j++) {
                        if (buttons[i][j].getIcon() != null) {
                            if (buttons[i][j].getIcon().equals(icon)) {
                                a = 1;
                            }
                        }
                    }
                }
            }
            if (buttons[row][col].getIcon() == null && a == 0) {
                buttons[row][col].setIcon(icon);
                if (icon.equals(red_agent)) {
                    actualEnv.add("red_agent", row, col);
                }
                if (icon.equals(blue_agent)) {
                    actualEnv.add("blue_agent", row, col);
                }
                if (icon.equals(yellow_agent)) {
                    actualEnv.add("yellow_agent", row, col);
                }
                if (icon.equals(white_agent)) {
                    actualEnv.add("white_agent", row, col);
                }
                if (icon.equals(green_agent)) {
                    actualEnv.add("green_agent", row, col);
                }
                if (icon.equals(treeIcon)) {
                    actualEnv.add("tree", row, col);
                }
                if (icon.equals(grassIcon)) {
                    actualEnv.add("grass", row, col);
                }
                if (icon.equals(gemIcon)) {
                    actualEnv.add("gem", row, col);
                }
                if (icon.equals(ironIcon)) {
                    actualEnv.add("iron", row, col);
                }
                if (icon.equals(goldIcon)) {
                    actualEnv.add("gold", row, col);
                }
                if (icon.equals(factory)) {
                    actualEnv.add("factory", row, col);
                }
                if (icon.equals(workbench)) {
                    actualEnv.add("workbench", row, col);
                }
            } else {
                showNotification("Unable to add");
            }
        }

        public void deleteObject(int row, int col) {
            //Environment env = readFromFile(userAddress);
            if (buttons[row][col].getIcon() != null) {
                Icon icon = buttons[row][col].getIcon();
                buttons[row][col].setIcon(null);

                if (icon.equals(red_agent)) {
                    actualEnv.delete("red_agent", row, col);
                }
                if (icon.equals(blue_agent)) {
                    actualEnv.delete("blue_agent", row, col);
                }
                if (icon.equals(yellow_agent)) {
                    actualEnv.delete("yellow_agent", row, col);
                }
                if (icon.equals(white_agent)) {
                    actualEnv.delete("white_agent", row, col);
                }
                if (icon.equals(green_agent)) {
                    actualEnv.delete("green_agent", row, col);
                }
                if (icon.equals(treeIcon)) {
                    actualEnv.delete("tree", row, col);
                }
                if (icon.equals(grassIcon)) {
                    actualEnv.delete("grass", row, col);
                }
                if (icon.equals(gemIcon)) {
                    actualEnv.delete("gem", row, col);
                }
                if (icon.equals(ironIcon)) {
                    actualEnv.delete("iron", row, col);
                }
                if (icon.equals(goldIcon)) {
                    actualEnv.delete("gold", row, col);
                }
                if (icon.equals(factory)) {
                    actualEnv.delete("factory", row, col);
                }
                if (icon.equals(workbench)) {
                    actualEnv.delete("workbench", row, col);
                }
            } else {
                showNotification("Unable to delete");
            }
        }

        private void showNotification(String message) {
            notificationLabel.setText(message);
            notificationTimer.restart();
        }

    }
}