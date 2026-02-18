package org.example;

import org.example.exception.BusinessException;
import org.example.logic.CleanerList;
import org.example.logic.Client;
import org.example.logic.Employee;

import java.util.Random;

public class Main {
    static void main() throws InterruptedException, BusinessException {

        Thread threadCleanerList = new Thread(new CleanerList());
        threadCleanerList.start();

        Random random = new Random();

        int min = 1000000000;
        int max = 1999999999;

        for(int i =1; i<=31; i++){
            int id = random.nextInt(max - min + 1) + min;
            Thread threadClient = new Thread(new Client(id));
            threadClient.start();
            Thread threadEmployee = new Thread(new Employee());
            threadEmployee.setDaemon(true);
            threadEmployee.start();
            Thread.sleep(1000);
        }
        threadCleanerList.interrupt();
        throw new BusinessException("Inició la función, no se permite el ingreso");
    }
}
