package org.example.logic;

import org.example.entity.MovieTheater;

import java.util.concurrent.locks.ReentrantLock;

public class Employee implements Runnable{

    private static final ReentrantLock lock = new ReentrantLock(true);

    @Override
    public void run() {
        lock.lock();
        String name = "Cine Colombia";
        try{
            if (MovieTheater.enableSeat()){
                System.out.println(name + " ha agregado 5 asientos.");
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(name + " no pudo agregar los asientos. ");
        }finally {
            lock.unlock();
        }
    }
}
