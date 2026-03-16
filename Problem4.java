import java.util.*;

class Problem4 {

    static HashMap<String,Set<String>> index = new HashMap<>();

    static List<String> getNgrams(String text,int n){

        String[] words=text.split(" ");
        List<String> res=new ArrayList<>();

        for(int i=0;i<=words.length-n;i++){

            StringBuilder sb=new StringBuilder();

            for(int j=0;j<n;j++){
                sb.append(words[i+j]).append(" ");
            }

            res.add(sb.toString().trim());
        }

        return res;
    }

    static void addDocument(String id,String text){

        List<String> grams=getNgrams(text,5);

        for(String g:grams){

            index.putIfAbsent(g,new HashSet<>());
            index.get(g).add(id);
        }
    }

    static Map<String,Integer> check(String text){

        List<String> grams=getNgrams(text,5);

        HashMap<String,Integer> count=new HashMap<>();

        for(String g:grams){

            if(index.containsKey(g)){

                for(String d:index.get(g)){
                    count.put(d,count.getOrDefault(d,0)+1);
                }
            }
        }

        return count;
    }

    public static void main(String[] args){

        addDocument("essay1","machine learning is very powerful technology used today");
        addDocument("essay2","machine learning is very powerful technology used everywhere");

        System.out.println(check("machine learning is very powerful technology"));
    }
}
