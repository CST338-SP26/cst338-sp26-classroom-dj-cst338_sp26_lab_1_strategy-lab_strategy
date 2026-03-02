import java.util.HashMap;

public class IMP extends Monster{
    public IMP(Integer maxHP, Integer xp, HashMap< String , Integer> items){
        super(maxHP,xp,items);
    }
    public String toString(){
        return "IMP haas :" + super .toString();
    }

}
