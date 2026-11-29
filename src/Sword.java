public class Sword {
    private double baseDamage ;
    private int level ;

    public Sword(double baseDamage, int level){
        if(baseDamage < 1 ){
            IO.print(" the base damage of sword ust start more than 1 or equal 1 !!!");
            return ;
        }
        if( level < 1 ){
            IO.print(" the level of sword must start more than 1 or equal 1 !!!");
            return ;
        }

        this.baseDamage =  baseDamage ;
        this.level = level ;
    }

    public void levelUpSword(){
        level++ ;
        return ;
    }

    public int levelOfSword (){
        return level ;
    }

    public double totalDamage(){
        return baseDamage*(1+0.1*level) ;
    }

    public double reduceSpeed_Sword(){
        return 0.1+0.04*level ;
    }

}
