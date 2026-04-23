package com.online_test_03;
import java.util.HashMap;
public class ActivityAggregator{
    private HashMap<String,Integer>data = new HashMap<>();
    public synchronized void add(String userId){
        if(data.containsKey(userId)){
            data.put(userId,data.get(userId)+ 1);
        }else{
            data.put(userId, 1);
        }
    }
    public HashMap<String,Integer>getData(){
        return data;
    }
}
