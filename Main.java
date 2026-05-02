public class Main {
    public static void main(String[] args) {

        Goblin goblin = new Goblin("Goblin Small", 50);
        Dragon dragon = new Dragon("Naga Hitam", 200, "Fire Blast");

        goblin.monsterSound();
        dragon.monsterSound();
    }
}
