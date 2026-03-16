import java.util.*;

class Problem7 {

    static HashMap<String,Integer> freq = new HashMap<>();

    static void addQuery(String q){

        freq.put(q,freq.getOrDefault(q,0)+1);
    }

    static List<String> search(String prefix){

        List<String> res=new ArrayList<>();

        for(String q:freq.keySet()){

            if(q.startsWith(prefix)){
                res.add(q);
            }
        }

        return res;
    }

    public static void main(String[] args){

        addQuery("java tutorial");
        addQuery("javascript");
        addQuery("java download");

        System.out.println(search("jav"));
    }
}
