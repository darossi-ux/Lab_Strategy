/**
 * [Implementation of Attack.java]
 *
 * @author Danielle Rossi
 * @version 0.1.0
 * @since 3/23/26
 */
public class MeleeAttack implements Attack {

    Monster attacker;

    public MeleeAttack(Monster attacker)
        this.attacker =attacker;
    }

    @Override
    public Integer attack(Monster target) {
        String message = attacker + " uses a melee attack on " + target;
        System.out.println(message);
        return null;
}
