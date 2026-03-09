import java.util.*;

class LRU<K,V> extends LinkedHashMap<K,V>{
    int cap;
    LRU(int cap){
        super(cap,0.75f,true);
        this.cap=cap;
    }
    protected boolean removeEldestEntry(Map.Entry<K,V> e){
        return size()>cap;
    }
}

public class week1assignment{
    static LRU<String,String> L1=new LRU<>(10000);
    static Map<String,String> L2=new HashMap<>();
    static Map<String,String> DB=new HashMap<>();

    static String getVideo(String id){
        if(L1.containsKey(id)) return L1.get(id);
        if(L2.containsKey(id)){
            String v=L2.get(id);
            L1.put(id,v);
            return v;
        }
        if(DB.containsKey(id)){
            String v=DB.get(id);
            L2.put(id,v);
            return v;
        }
        return null;
    }

    public static void main(String[] args){
        DB.put("v1","video data");
        System.out.println(getVideo("v1"));
        System.out.println(getVideo("v1"));
    }
}