public class main {
    public static void main(String[] args) {
        Knight k = new Knight();
        k.setCharacterName("Knight");
        k.setScore(1000000);
        k.setClassType("Warrior");
        k.setWeaponType("Sword");
        k.setArmor(100);
        k.setSkills("Slash, Shield Bash");
        System.out.println();
        k.tampilkanInfo();
        System.out.println();
        k.tampilkanInfoKnight();

        Mage m = new Mage();
        m.setCharacterName("Mage");
        m.setScore(500000);
        m.setClassType("Spellcaster");
        m.setMagicType("Elemental");
        m.setMana(50);
        m.setElement("Fire");
        m.setSkills("Fireball, Ice Spike");
        System.out.println();
        m.tampilkanInfo();
        System.out.println();
        m.tampilkanInfoMage();

    }
}
