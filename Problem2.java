import java.util.*;

class Problem2 {

    static HashMap<String,Integer> stock = new HashMap<>();
    static HashMap<String,Queue<Integer>> waiting = new HashMap<>();

    static synchronized String purchase(String product,int user){

        int s = stock.getOrDefault(product,0);

        if(s>0){
            stock.put(product,s-1);
            return "Success remaining "+(s-1);
        }
        else{
            waiting.get(product).add(user);
            return "Added to waiting list";
        }
    }

    public static void main(String[] args){

        stock.put("IPHONE15",100);
        waiting.put("IPHONE15",new LinkedList<>());

        System.out.println(purchase("IPHONE15",101));
        System.out.println(purchase("IPHONE15",102));
    }
}
