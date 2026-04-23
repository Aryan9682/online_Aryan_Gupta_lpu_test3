package com.online_test_03;
import java.io.File;
import java.util.ArrayList;
public class Main{
    public static void main(String[] args){
        String folderPath = "src/main/resources/logs";
        File folder = new File(folderPath);
        ActivityAggregator aggregator= new ActivityAggregator();
        ArrayList<Thread> threads = new ArrayList<>();
        if(!folder.exists()||!folder.isDirectory()){
            System.out.println("Logs folder not found");
            return;
        }
        File[] files = folder.listFiles();
        if(files == null ||files.length == 0){
            System.out.println("No log files present");
            return;
        }
        for(File f :files){
            if(f.isFile()){
                Thread t = new Thread(new LogProcessor(f.getPath(),aggregator));
                threads.add(t);
                t.start();
            }
        }
        for(Thread t: threads){
            try{
                t.join();
            }catch(Exception e){
                System.out.println("Thread join error");
            }
        }
        ReportGenerator.generate(aggregator.getData());

        System.out.println("Report generated!");
    }
}
