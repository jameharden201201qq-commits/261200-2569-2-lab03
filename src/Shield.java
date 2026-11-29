public class Shield {

    private int level ;
    private double baseDefend ;

    public Shield(double baseDefend, int level){
        if(baseDefend < 1){
            IO.println("The base defend of shield must more than 1 or equal 1 !!!");
            return ;
        }
        if(level < 1 ){
            IO.println("The level of shield must more than 1 or equal 1 !!!") ;
            return ;
        }
        this.level = level ;
        this.baseDefend = baseDefend ;
    }

    public void levelUpShield(){
        level ++ ;
        return  ;
    }

    public int levelOfShield(){
        return level ;
    }
    public double totalShield(){
        return baseDefend*(1+0.05*level) ;
    }
    public double reduceSpeed_Shield(){
        return 0.1+0.08*level ;
    }


}
