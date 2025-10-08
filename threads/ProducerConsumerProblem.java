package com.mycompany.mavenproject1.threads;

import java.util.LinkedList;

public class ProducerConsumerProblem {
    LinkedList<Integer> memoryBuffer = new LinkedList<>();
    int capacity = 2;

    public void produce() throws InterruptedException{
        int value = 0;
        while(true){
            synchronized (this){
                // check if the memory buffer is full
                if (memoryBuffer.size() == capacity){
                    System.out.println("List is full, producer is waiting...");
                    notify();
                    wait();
                }

                memoryBuffer.add(value);
                value++;

                // notifies the consumer thread that now it can start consuming
                notify();

                // sleep the thread for 1 second
                Thread.sleep(1000);
            }
        }
    }

    public void consumer() throws InterruptedException{
        while (true){
            synchronized (this){
                if (memoryBuffer.isEmpty()){
                    notify();
                    wait();
                }

                int val = memoryBuffer.removeFirst();
                System.out.println("Consumer consumed-" + val);

                notify();

                Thread.sleep(1000);
            }
        }
    }

}
