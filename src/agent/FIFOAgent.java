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
 * Agent using FIFO way to perform intentionProgression
 */
public class FIFOAgent extends Agent {

    public FIFOAgent(String name) {
        super(name);
    }

    public FIFOAgent(String name, int senseRange) {
        super(name, senseRange);
    }

    /**
     * this method utilize the intention progression method with a parameter which points to a current progressing intention
     * <p>
     * a fifo agent completes entire top-level goals one by one
     * e.g., we have g1 g2 as top-level, agent will do complete g1 entirely before going to g2
     */
    @Override
    public Step intentionProgression() {
        int index = intentionStacks.indexOf(currentIntention);
        if ((index == (intentionStacks.size() - 1)) && currentIntention.completed())
            return null;
            // else there have top level goals not complete
        else if (currentIntention.completed())
            currentIntention = intentionStacks.get(index + 1);
        return intentionProgression(currentIntention);
    }

}
