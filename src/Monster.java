import java.util.HashMap;

/**
 * [Practice converting UML to code, creating abstract classes & concrete classes.]
 *
 * @author Danielle Rossi
 * @version 0.1.0
 * @since 3/22/26
 */

import java.util.HashMap;
import java.util.Objects;

public abstract class Monster {
    private Integer hp;
    private Integer xp = 10;    //default value
    private Integer maxHP;
    private HashMap<String, Integer> items;

public Monster (Integer maxHP, Integer xp, HashMap<String, Integer> items){
    this.maxHP = maxHP;
    hp = this.maxHP;
    this.xp = xp;
    this.items= items;
}

@Override
public String toString() {
    return "hp=" + hp + "/" + maxHP;


}

    public Integer getHp() {
        return hp;
    }

    public void setHp(Integer hp) {
        this.hp = hp;


    }

    public Integer getXp() {
        return xp;


    }

    public HashMap<String, Integer> getItems() {
        return items;
    }

    public void setItems(HashMap<String, Integer> items) {
        this.items = items;



    }

    public Integer getMaxHP() {
        return maxHP;



    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Monster monster)) return false;

        return Objects.equals(getHp(), monster.getHp()) && Objects.equals(getXp(), monster.getXp()) && Objects.equals(getMaxHP(), monster.getMaxHP()) && Objects.equals(getItems(), monster.getItems());
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(getHp());
        result = 31 * result + Objects.hashCode(getXp());
        result = 31 * result + Objects.hashCode(getMaxHP());
        result = 31 * result + Objects.hashCode(getItems());
        return result;
    }

