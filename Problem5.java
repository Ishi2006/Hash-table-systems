import java.util.*;

class Problem5 {

    static HashMap<String,Integer> pageViews = new HashMap<>();
    static HashMap<String,Set<String>> visitors = new HashMap<>();

    static void process(String url,String user){

        pageViews.put(url,pageViews.getOrDefault(url,0)+1);

        visitors.putIfAbsent(url,new HashSet<>());
        visitors.get(url).add(user);
    }

    public static void main(String[] args){

        process("/news","user1");
        process("/news","user2");
        process("/sports","user3");

        System.out.println(pageViews);
        System.out.println(visitors);
    }
}
