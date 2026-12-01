public class Knight extends Game {
    private String weaponType;
    private int armor;
    private String skills;

    public Knight(){
        super();
        this.weaponType = "";
        this.armor = 0;
        this.skills = "";
    }

    public void setWeaponType(String weaponType){
        this.weaponType = weaponType;
    }

    public void setArmor(int armor){
        if (armor <= 0){
            System.out.println("Kondisi armor Lemah, segera Mundurr");
        }
        else {
            System.out.println("MAJU LAGI BANGGG!!!!!!");
        }
        this.armor = armor;
    }

    public void setSkills(String skills){
        this.skills = skills;
    }

    public String getWeaponType(){
        return this.weaponType;
    }

    public int getArmor(){
        return this.armor;
    }

    public String getSkills(){
        return this.skills;
    }

    public void tampilkanInfoKnight(){
        System.out.println("Weapon Type: " + this.weaponType);
        System.out.println("Armor: " + this.armor);
        System.out.println("Skills: " + this.skills);
    }

}
