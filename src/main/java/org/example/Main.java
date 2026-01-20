package org.example;

import org.example.entities.AccountEntity;
import org.example.entities.BusinessAccountEntity;
import org.example.entities.SavingsAccountEntity;

public class Main {
    public static void main(String[] args) {
//        AccountEntity acc = new AccountEntity(1001, "Alex", 0.0);
//        BusinessAccountEntity bacc = new BusinessAccountEntity(1002, "Maria",
//                0.0, 500.0);
//
//
//        //upcasting
//
//        AccountEntity acc1 = bacc;
//        AccountEntity acc2 = new BusinessAccountEntity(1003, "bob", 0.0, 200.0);
//
//        //downcasting
//        BusinessAccountEntity acc3 = (BusinessAccountEntity) acc2;
//        if (acc3  instanceof  BusinessAccountEntity){
//            BusinessAccountEntity acc4 = (BusinessAccountEntity) acc3;
//        }

        AccountEntity acc = new AccountEntity(1001, "Alex", 1000.0);
        acc.withDraw(200.0);
        System.out.println(acc.getBalanceAccount());

        AccountEntity acc1 = new SavingsAccountEntity(1002, "Maria", 1000.0, 0.01);
        acc1.withDraw(200.0);
        System.out.println(acc1.getBalanceAccount());

        AccountEntity acc2 = new BusinessAccountEntity(1003, "Bob", 1000.0, 500.0);
        acc2.withDraw(200.0);
        System.out.println(acc2.getBalanceAccount());
    }
}