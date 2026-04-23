package com.online_test_03;
import java.io.BufferedReader;
import java.io.FileReader;

public class LogProcessor implements Runnable{
    private String filePath;
    private ActivityAggregator aggregator;
    public LogProcessor(String filePath,ActivityAggregator aggregator) {
        this.filePath = filePath;
        this.aggregator = aggregator;
    }
    public void run(){
        try{
            BufferedReader br= new BufferedReader(new FileReader(filePath));
            String line;
            while((line =br.readLine())!=null){
                String[] parts =line.split(" ");
                if(parts.length !=3){
                    continue;
                }
                LogEntry entry = new LogEntry(parts[0],parts[1],parts[2]);

                aggregator.add(entry.userId);
            }
            br.close();
        }catch(Exception e){
            System.out.println("Error reading: "+filePath);
        }
    }
}
