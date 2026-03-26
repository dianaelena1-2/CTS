package cts.curs.program;

import cts.curs.Cuptor.Cuptor;
import cts.curs.Cuptor.Preparat;
import cts.curs.eagerInitialization.SingletonEager;
import cts.curs.lazyInitialization.SingletonLazy;

public class Main {
    public static void main(String[] args){
        SingletonEager s1;
        SingletonEager s2;
        s1 = SingletonEager.getInstance();
        s2 = SingletonEager.getInstance();
        if(s1==s2)
            System.out.println("Instante identice eager");
        else
            System.out.println("Instantele nu sunt identice");

        SingletonLazy s3;
        SingletonLazy s4;
        s3 = SingletonLazy.getInstance();
        s4 = SingletonLazy.getInstance();
        if(s3==s4)
            System.out.println("Instante identice lazy");
        else
            System.out.println("Instantele nu sunt identice");

        Cuptor c1;
        c1 = Cuptor.getInstance();
        Preparat p1 = new Preparat("Friptura");
        Preparat p2 = new Preparat("Lasagna");
        c1.addPreparat(p1);
        c1.addPreparat(p2);
        System.out.println(c1);
    }
}
