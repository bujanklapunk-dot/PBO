public class Game {
    private String characterName;
    private int score;
    private String classType;

    public Game(){
        this.characterName = "";
        this.score = 0;
        this.classType = "";
    }

    public void setCharacterName(String characterName){
        this.characterName = characterName;
    }

    public void setScore(int score){
        if (score >= 1000000) {
            System.out.println("===== you win =====");
        }
        else {
            System.out.println("===== you lose =====");
        }
        this.score = score;
    }

    public void setClassType(String classType){
        this.classType = classType;
    }

    public String getCharacterName(){
        return this.characterName;
    }

    public int getScore(){
        return this.score;
    }

    public String getClassType(){
        return this.classType;
    }

    public void mulaiGame(){
        System.out.println("===== Game Start =====");
    }

    public void tampilkanInfo(){
        System.out.println("Character Name: " + this.characterName);
        System.out.println("Class Type: " + this.classType);
    }

}
