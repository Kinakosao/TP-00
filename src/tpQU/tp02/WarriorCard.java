package  tpQU.tp02;


/** Class description, its role
* @author <a href=mail:benjamin.hanquart.etu@univ-lille.fr>Benjamin H</a>
* @version 0.0.0.0.1
*/


public class WarriorCard {
    /** documentation on attribute 
     * @param name = nom guerriers
     * @param strength = force du guerrier
     * @param agility= agilité du guerrier */

    private String name;
    private int strength;
    private int agility;
    /** Constructor of the class WarriorCard with all attribute 
     * @param name= nom guerriers
     * @param strength = force du guerrier
     * @param agility = agilité du guerrier
    */
    public WarriorCard(String name, int strength, int agility) {
        this.name = name;
        this.strength = strength;
        this.agility = agility;
    }

    /** methode equals pour comparer deux classe WarriorCard */
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        WarriorCard other = (WarriorCard) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        return true;
    }
    /** getter of Name
     * @return String
    */
    public String getName() {
        return name;
    }
    /** setter for name 
     * @param name = nom guerrier
    */
    public void setName(String name) {
        this.name = name;
    }
    /** getter of Strength
     * @return int
    */
    public int getStrength() {
        return strength;
    }
    /** setter for strength 
     * @param strength = force du guerrier
    */
    public void setStrength(int strength) {
        this.strength = strength;
    }
    /** getter of agility 
     * @return int
    */
    public int getAgility() {
        return agility;
    }
    /** setter for agility 
     * @param agility = agilité du guerrier
    */
    public void setAgility(int agility) {
        this.agility = agility;
    }

    /** comparaison de strength qui renvoi la differrence
     * @return int
     * @param other = guerrier pour comparaison de force
    */
    public int compareStrength(WarriorCard other){
        return (this.getStrength()-other.getStrength());
    }
    /** comparaison de agility qui renvoi la difference
     * @return int
     * @param other = guerrier pour comparaison de agilité
    */
    public int compareAgility(WarriorCard other){
        return (this.getAgility()-other.getAgility());
    }
    /** methode toString qui permet de renvoyer sous forme nom[S=strength,A=agility]. 
     * @return string
    */
    public String toString() {
        return name + "[S=" + strength + ",A=" + agility + "]";
    }
        







}

