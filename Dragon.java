public class Dragon extends Monster {
    private String fireDamage;

    public Dragon(String name, int baseHp, String fireDamage) {
        super(name, baseHp); 
        this.fireDamage = fireDamage;
    }

    @Override
    public void monsterSound() {
        System.out.println("ROOAAR! Naga menyemburkan api " + fireDamage + "!");
    }
}
