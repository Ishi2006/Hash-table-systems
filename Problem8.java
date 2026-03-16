
class Problem8 {

    static String[] table = new String[500];

    static int hash(String plate){
        return Math.abs(plate.hashCode())%500;
    }

    static int park(String plate){

        int i=hash(plate);

        while(table[i]!=null){
            i=(i+1)%500;
        }

        table[i]=plate;

        return i;
    }

    public static void main(String[] args){

        System.out.println(park("ABC123"));
        System.out.println(park("XYZ999"));
    }
}
