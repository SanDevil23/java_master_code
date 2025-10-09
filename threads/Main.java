package com.mycompany.mavenproject1.threads;

public class Main {

    public static void main(String[] args) throws InterruptedException{
        final ProducerConsumerProblem pc = new ProducerConsumerProblem();

        // producer thread
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                try{
                    pc.produce();
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        });

        // consumer thread
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                try{
                    pc.consume();
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        });

        // starting the threads
        t1.start();
        t2.start();

        t1.join();
        t2.join();
    }
}
