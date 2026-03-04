package enum_ex;




 enum Day {
    MONDAY(1),
    TUESDAY(2);
    private int value;

    private Day(int value) {
        this.value = value;
    }

    public int D(){
        return value;
    }
}

public class Main {

    public static void main(String[] args) {
        
        Day d = Day.values()[1];
        Day m = Day.TUESDAY;
        System.out.println(" d :"+d);
        System.out.println(" m :"+m);
    }


    
}
