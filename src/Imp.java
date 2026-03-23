/**
 * [Imp Monster]
 *
 * @author Danielle Rossi
 * @version 0.1.0
 * @since 3/22/26
 */

import java.util.HashMap;

public class Imp extends Monster{

        public Imp(Integer maxHP, Integer xp, HashMap<String, Integer> items) {
            super(maxHP, xp, items);
        }

        @Override
        public String toString () {
            return "Imp has : " + super.toString();
        }

}

