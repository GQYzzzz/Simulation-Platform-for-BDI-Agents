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

/**
 * A Plan class for associative goals
 * a plan contains primitive actions and sub-goals, see planBody for detailed pre-defined procedures
 */
public abstract class Plan {
    Agent agent;
    String strategy, item;
    /**
     * Contains specific procedural to accomplish the goal that this plan serves.
     */
    Step[] planBody;

    /**
     * Check preCondition of whether a plan can be applied
     */
    public abstract boolean checkPreCondition();

    public Step[] getPlanBody() {
        return planBody;
    }
}
