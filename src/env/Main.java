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

import java.io.IOException;

/**
 * for testing purpose
 */
public class Main {
    public static void main(String[] args) throws IOException {
        Environment env = FileReader.readFromFile("config/env.txt");
        FileReader.readAgentFromFile("config/agent.txt", env);
        System.out.println("\n\n" + env.envModel + "\n\n");
        env.findAgent("red_agent-FIFO=1 stick,bed;blue_agent-FIFO=4 stick");
////        System.out.println(env.agents); this only to check we successfully store these agents
        int n = 1;
        env.findOneAgent("yellow_agent-FIFO=2 bed");
        while (!env.check_end()) {
            System.out.println(n + " simulation");
            System.out.println(env.predicateToStr(env.simulate(false)));
            n = n + 1;
        }
        System.out.println("\n\n" + env.envModel + "\n\n");

//        Environment env2 = new Environment("random");
//        System.out.println(env2.print_initial());

//        InputStream inputStream = Main.class.getResourceAsStream("/profile/agent.properties");
//        System.out.println(inputStream);
//        Properties properties = new Properties();
//        properties.load(inputStream);
//
//        System.out.println("name = " + properties.getProperty("FIFO"));
//        System.out.println("age = " + properties.getProperty("RR"));
//        Properties properties=new Properties();
//        try {
//            OutputStream outputStream=new FileOutputStream("src/profile/agent.properties");
//            properties.setProperty("FIFO", "FIFOAgent");
//            properties.setProperty("RR", "RRAgent");
//            properties.store(outputStream,"Zhongyang HUA");
//            outputStream.close();
//        } catch (FileNotFoundException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }



        /*Environment env1 = new Environment();
//        System.out.println(env1.print_initial()); when it is empty you shouldn't use this method
        env1.add("tree", 2, 3);
        //you also can't print out the env.envModel when it is empty, so we add a tree here
        System.out.println(env1.envModel + "\n");
        env1.add("red_agent", 1, 1);
        System.out.println(env1.envModel + "\n");
        env1.delete("red_agent", 1, 1);
        System.out.println(env1.envModel);
        Environment env2 = new Environment("random");
        System.out.println(env2.print_initial());
        // random only produce one red_agent, at least one tree, at least one workbench, random other sources

        System.out.println("\n\n" + env2.envModel + "\n\n");
*/

    }
}

