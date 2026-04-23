package com.online_test_03;
import java.util.*;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.*;

public class ReportGenerator{
    public static void generate(HashMap<String,Integer> data){
        try{
            FileWriter fw =new FileWriter("report.txt");
            fw.write("USER ACTIVITY REPORT\n");
            List<Map.Entry<String,Integer>>list =new ArrayList<>(data.entrySet());
            list.sort((a,b)-> b.getValue() -a.getValue());
            for(Map.Entry<String,Integer> e : list){
                fw.write(e.getKey() +": "+ e.getValue()+ " actions\n");
            }
            if(!list.isEmpty()){
                fw.write("\nMost Active User: " +list.get(0).getKey());
            }
            fw.close();
        }catch(Exception e){
            System.out.println("Error writing file");
        }
    }
}
