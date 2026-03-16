import java.util.*;

class Problem3 {

    static class Entry{
        String ip;
        long expiry;

        Entry(String ip,long ttl){
            this.ip=ip;
            this.expiry=System.currentTimeMillis()+ttl;
        }
    }

    static HashMap<String,Entry> cache = new HashMap<>();

    static String resolve(String domain){

        if(cache.containsKey(domain)){
            Entry e = cache.get(domain);

            if(System.currentTimeMillis()<e.expiry){
                return "Cache HIT "+e.ip;
            }
        }

        String ip="172.217.14."+new Random().nextInt(255);

        cache.put(domain,new Entry(ip,300000));

        return "Cache MISS "+ip;
    }

    public static void main(String[] args){

        System.out.println(resolve("google.com"));
        System.out.println(resolve("google.com"));
    }
}
