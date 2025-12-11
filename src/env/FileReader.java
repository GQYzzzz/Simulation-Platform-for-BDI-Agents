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

package env;

import fol.Constant;
import fol.Location;
import fol.Model;
import fol.Predicate;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * The FileReader is used to read the env and agent content
 */
public class FileReader {
    /**
     * this readFrom File is used to create an environment according to the env.txt
     *
     * @param path This String is the path we make the env.txt
     * @return env which is created by the env.txt
     */
    public static Environment readFromFile(String path) {
        ArrayList<String> objects = new ArrayList<String>();
        Model envModel = new Model();

        try (BufferedReader br = new BufferedReader(new java.io.FileReader(path))) {
            br.readLine();
            br.readLine();
            String line = br.readLine();
            String object;
            while ((line != null) && (!line.isEmpty())) {
                object = line.replace("(", ",");
                object = object.replace(")", "");
                object = object.replace(" ", "");
                objects.add(object);
                line = br.readLine();
            }
            int x, y;
            String name = "";
            for (int i = 0; i < objects.size(); i++) {
                name = objects.get(i);
                String[] value = name.split(",");
                x = Integer.valueOf(value[1]);
                y = Integer.valueOf(value[2]);
                envModel.addPredicate(new Predicate("At", new Constant(value[0]), new Location(x, y)));
                name = "";
            }


        } catch (IOException e) {
            System.out.println("An IOException happens while reading from a file: " + path);
            return null;
        }
        Environment env = new Environment(envModel);
        return env;
    }

    /**
     * this readFrom File is used to create add agents to the environment according to the agent.txt
     *
     * @param path is the place of agent.txt
     * @param env  is the env which needs the agents' contents
     */
    public static void readAgentFromFile(String path, Environment env) {
        ArrayList<String> objects = new ArrayList<String>();

        try (BufferedReader br = new BufferedReader(new java.io.FileReader(path))) {
            br.readLine();
            br.readLine();
            String line = br.readLine();
            String object;
            while ((line != null) && (!line.isEmpty())) {
                object = line.replace("{Location:", "");
                object = object.replace("(", "");
                object = object.replace(")", "");
                object = object.replace("},{Have", "");
                object = object.replace("}", "");
                object = object.replace(",", ":");
                objects.add(object);
                line = br.readLine();
            }
            int x, y;
            String name = "";
            for (int i = 0; i < objects.size(); i++) {
                name = objects.get(i);
                String[] value = name.split(":");
                x = Integer.valueOf(value[1]);
                y = Integer.valueOf(value[2]);
                env.envModel.addPredicate(new Predicate("At", new Constant(value[0]), new Location(x, y)));
                name = "";
                if (value.length == 3) {
                    continue;
                } else {
                    for (int num = 3; num < value.length; num++) {
                        env.envModel.addPredicate(new Predicate("Have", new Constant(value[0]), new Constant(value[num])));
                    }
                }
            }


        } catch (IOException e) {
            System.out.println("An IOException happens while reading from a file: " + path);
        }
    }
}
