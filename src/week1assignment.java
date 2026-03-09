import java.util.*;

public class week1assignment {
    static Map<String,Integer> pageViews=new HashMap<>();
    static Map<String,Set<String>> uniqueVisitors=new HashMap<>();
    static Map<String,Integer> sources=new HashMap<>();

    static void processEvent(String url,String user,String source){
        pageViews.put(url,pageViews.getOrDefault(url,0)+1);
        uniqueVisitors.putIfAbsent(url,new HashSet<>());
        uniqueVisitors.get(url).add(user);
        sources.put(source,sources.getOrDefault(source,0)+1);
    }

    static void dashboard(){
        PriorityQueue<Map.Entry<String,Integer>> pq=new PriorityQueue<>((a,b)->b.getValue()-a.getValue());
        pq.addAll(pageViews.entrySet());
        int i=0;
        while(!pq.isEmpty()&&i<10){
            var e=pq.poll();
            System.out.println(e.getKey()+" "+e.getValue()+" "+uniqueVisitors.get(e.getKey()).size());
            i++;
        }
        for(String s:sources.keySet()) System.out.println(s+" "+sources.get(s));
    }

    public static void main(String[] args){
        processEvent("/news","u1","google");
        processEvent("/news","u2","facebook");
        processEvent("/sports","u3","direct");
        dashboard();
    }
}