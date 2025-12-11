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

package step.plan;

import agent.Agent;
import step.Step;
import step.action.Make;
import step.goal.Fetch;
import step.goal.Manufacture;
import step.goal.MoveToItem;

public class ManufacturePlan extends Plan {
    public ManufacturePlan(Agent agent, String item) {
        this.agent = agent;
        this.item = item;
        switch (item) {
            case "stick", "board" ->
                    planBody = new Step[]{new Fetch(agent, "wood"), new MoveToItem(agent, "workbench"), new Make(agent, item)};
            case "iron axe" ->
                    planBody = new Step[]{new Fetch(agent, "iron"), new Manufacture(agent, "stick"), new MoveToItem(agent, "workbench"), new Make(agent, item)};
            case "golden axe" ->
                    planBody = new Step[]{new Fetch(agent, "gold"), new Manufacture(agent, "stick"), new MoveToItem(agent, "workbench"), new Make(agent, item)};
            case "gem axe" ->
                    planBody = new Step[]{new Fetch(agent, "gem"), new Manufacture(agent, "stick"), new MoveToItem(agent, "workbench"), new Make(agent, item)};
            case "bed" ->
                    planBody = new Step[]{new Fetch(agent, "grass"), new Manufacture(agent, "board"), new MoveToItem(agent, "workbench"), new Make(agent, item)};
            case "bridge" ->
                    planBody = new Step[]{new Fetch(agent, "iron"), new Manufacture(agent, "board"), new MoveToItem(agent, "factory"), new Make(agent, item)};
            case "cloth" ->
                    planBody = new Step[]{new Fetch(agent, "grass"), new MoveToItem(agent, "factory"), new Make(agent, item)};
            default ->
                    throw new RuntimeException("item have invalid name\n exception happened in ManufacturePlan class");
        }
    }

    @Override
    public boolean checkPreCondition() {
        return true;
    }
}
