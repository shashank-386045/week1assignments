import java.util.*;

class Slot{
    String plate;
    long entry;
}

public class week1assignment{
    static Slot[] table=new Slot[500];

    static int hash(String s){
        return Math.abs(s.hashCode())%table.length;
    }

    static int park(String plate){
        int i=hash(plate);
        int start=i;
        while(table[i]!=null){
            i=(i+1)%table.length;
            if(i==start) return -1;
        }
        table[i]=new Slot();
        table[i].plate=plate;
        table[i].entry=System.currentTimeMillis();
        return i;
    }

    static void exit(String plate){
        for(int i=0;i<table.length;i++){
            if(table[i]!=null&&table[i].plate.equals(plate)){
                table[i]=null;
                return;
            }
        }
    }

    public static void main(String[] args){
        System.out.println(park("ABC123"));
        System.out.println(park("XYZ999"));
        exit("ABC123");
    }
}