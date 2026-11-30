public class Character{
    private int level ;
    private double hp ;
    private double mana ;
    private double Run_speed ;
    private Sword sword ;
    private Shield shield ;

    public  Character(int level, double Run_speed){
        if(level < 1){
            IO.println(" Level must start more than 1 or equal 1 !!!");
            return ;
        }

        if(Run_speed < 1){
            IO.println(" RunSpeed must start more than 1 or equal 1 !!! ");
            return ;
        }
        this.level = level ;
        this.hp = 100+10*level;
        this.mana = 50+2*level ;
        this.Run_speed = Run_speed*(1+0.03*level) ;
        this.sword = null ;
        this.shield = null ;
    }
    
    public void levelUp(){
        level++;
        mana = 50+2*level ;
        hp = 100+10*level ;
        Run_speed = Run_speed*(1+0.03*level);

        return ;
    }

    public void equipSword(Sword sword){
        this.sword = sword ;
    }

    public void unequipSword(){
        this.sword = null ;
    }


    public  double totalDamage(){
        if(this.sword == null){
            return 0.0 ;
        }else{
            return this.sword.totalDamage();
        }
    }

    public void equipShield(Shield shield){
        this.shield = shield ;
    }

    public void unequipShield(){
        this.shield = null ;
    }

    public double totalShield(){
        if(this.shield == null){
            return 0.0;
        }else{
            return this.shield.totalShield();
        }
    }

    public int level(){
        return level ;
    }

    public int Level(){
        return  level ;
    }

    public double MaxHp(){
        return 100+10*level ;
    }

    public double NowHp(){
        return hp ;
    }

    public double MaxMana(){
        return 50+2*level ;
    }

    public double NowMana(){
        return mana ;
    }

    public double RunSpeedNow() {

        if (this.shield == null && this.sword == null) {
            return Math.max(Run_speed, 0);
        } else if (this.shield != null && this.sword == null) {
            return Math.max(Run_speed - Run_speed * this.shield.reduceSpeed_Shield(), 0);
        } else if (this.shield == null && this.sword != null) {
            return Math.max(Run_speed - Run_speed * this.sword.reduceSpeed_Sword(), 0);
        } else {
            return Math.max(Run_speed - Run_speed * this.sword.reduceSpeed_Sword() - Run_speed * this.shield.reduceSpeed_Shield(), 0);
        }
    }

    public double maxSpeed(){
        return Run_speed ;
    }
//////////////////////
    public void attack(Character target){
        if(target == null){
            return ;
        }

        double damage = this.totalDamage() ;
        target.takeDamage(damage);
    }

    public void takeDamage(double damaged){
        double netDamage = damaged -this.totalShield();
        if(netDamage > 0){
            this.hp = Math.max(this.hp - netDamage,0);

        }
    }
}