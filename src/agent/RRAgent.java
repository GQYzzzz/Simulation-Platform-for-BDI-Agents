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

package agent;

import step.Step;

/**
 * Agent using Round Robin way to perform intentionProgression
 */
public class RRAgent extends Agent {

    public RRAgent(String name) {
        super(name);
    }

    public RRAgent(String name, int senseRange) {
        super(name, senseRange);
    }

    /**
     * this method utilize the intention progression method with a parameter which points to a current progressing intention
     * <p>
     * a Round Robin agent completes top-level goals' next action one by one
     * e.g., we have g1 g2 as top-level, agent will do an action in g1, after that do an action in g2, so on and so forth
     */
    @Override
    public Step intentionProgression() {
        // if only one top level goal
        if (intentionStacks.size() == 1)
            return intentionProgression(currentIntention);

        // else have multiple top level goals, moving to the next executable goal
        int index = intentionStacks.indexOf(currentIntention);
        do {
            index++;
            // if index out of bound, move to 0 index
            if (index == intentionStacks.size())
                index = 0;
        } while (intentionStacks.get(index).completed());
        currentIntention = intentionStacks.get(index);
        return intentionProgression(currentIntention);
    }
}
