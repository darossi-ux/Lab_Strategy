/**
 * [Kobold monster]
 *
 * @author Danielle Rossi
 * @version 0.1.0
 * @since 3/22/26
 */

import java.util.HashMap;

public class Kobold extends Monster{

    public Kobold(Integer maxHP, Integer xp, HashMap<String, Integer> items) {
        super(maxHP, xp, items);
    }

    @Override
    public String toString () {
        return "Kobold has : " + super.toString();
    }