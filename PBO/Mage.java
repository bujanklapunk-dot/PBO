public class Mage extends Game{
    private String magicType;
    private int mana;
    private String element;
    private String Skills;

    public Mage(){
        super();
        this.magicType = "";
        this.mana = 0;
        this.element = "";
        this.Skills = "";
    }

    public void setMagicType(String magicType){
        this.magicType = magicType;
    }

    public void setMana(int mana){
        if (mana <= 0){
            System.out.println("efek pusing, badan panas, tidak bisa menggunakan Skill");
        }
        else {
            System.out.println("Mage is ready to cast spells");
        }
        this.mana = mana;
    }

    public void setSkills(String Skills){
        this.Skills = Skills;
    }

    public void setElement(String element){
        this.element = element;
    }

    public String getMagicType(){
        return this.magicType;
    }

    public int getMana(){
        return this.mana;
    }

    public String getSkills(){
        return this.Skills;
    }

    public String getElement(){
        return this.element;
    }

    public void tampilkanInfoMage(){
        System.out.println("Magic Type: " + this.magicType);
        System.out.println("Mana: " + this.mana);
        System.out.println("Element: " + this.element);
        System.out.println("Skills: " + this.Skills);
    }

}
