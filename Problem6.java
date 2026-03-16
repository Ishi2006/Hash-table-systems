import java.util.*;

class Problem6 {

    static class Bucket{

        int tokens;
        long last;

        Bucket(){
            tokens=1000;
            last=System.currentTimeMillis();
        }
    }

    static HashMap<String,Bucket> clients = new HashMap<>();

    static boolean allow(String id){

        clients.putIfAbsent(id,new Bucket());

        Bucket b=clients.get(id);

        if(System.currentTimeMillis()-b.last>3600000){
            b.tokens=1000;
            b.last=System.currentTimeMillis();
        }

        if(b.tokens>0){
            b.tokens--;
            return true;
        }

        return false;
    }

    public static void main(String[] args){

        System.out.println(allow("client1"));
        System.out.println(allow("client1"));
    }
}
