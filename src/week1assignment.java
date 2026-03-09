import java.util.*;

class TokenBucket{
    long tokens;
    long last;
    long max;
    long rate;

    TokenBucket(long max,long rate){
        this.max=max;
        this.rate=rate;
        this.tokens=max;
        this.last=System.currentTimeMillis();
    }

    synchronized boolean allow(){
        long now=System.currentTimeMillis();
        long add=(now-last)/1000*rate;
        tokens=Math.min(max,tokens+add);
        last=now;
        if(tokens>0){
            tokens--;
            return true;
        }
        return false;
    }
}

public class week1assignment{
    static Map<String,TokenBucket> map=new HashMap<>();

    static boolean check(String id){
        map.putIfAbsent(id,new TokenBucket(1000,1));
        return map.get(id).allow();
    }

    public static void main(String[] args){
        for(int i=0;i<5;i++) System.out.println(check("abc123"));
    }
}