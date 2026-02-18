package org.example.logic;

import org.example.entity.MovieTheater;

import java.util.concurrent.locks.ReentrantLock;

public class CleanerList implements Runnable{

    private static final ReentrantLock lock = new ReentrantLock(true);

    @Override
    public void run() {
        while(true){
            try {
                lock.lock();
                MovieTheater.clearList();
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
