import java.util.*;

class Transaction{
    int id;
    int amount;
    Transaction(int id,int amount){
        this.id=id;
        this.amount=amount;
    }
}

public class week1assignment{
    static List<int[]> twoSum(List<Transaction> list,int target){
        Map<Integer,Transaction> map=new HashMap<>();
        List<int[]> res=new ArrayList<>();
        for(Transaction t:list){
            int comp=target-t.amount;
            if(map.containsKey(comp)) res.add(new int[]{map.get(comp).id,t.id});
            map.put(t.amount,t);
        }
        return res;
    }

    public static void main(String[] args){
        List<Transaction> list=new ArrayList<>();
        list.add(new Transaction(1,500));
        list.add(new Transaction(2,300));
        list.add(new Transaction(3,200));
        System.out.println(twoSum(list,500).size());
    }
}