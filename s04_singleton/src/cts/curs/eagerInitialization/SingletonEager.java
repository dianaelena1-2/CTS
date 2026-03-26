package cts.curs.eagerInitialization;

public class SingletonEager {
    private static final SingletonEager instance = new SingletonEager();
    //SingletonData sunt private si ele

    //constructor PRIVAT
    private SingletonEager() {

    }

    public static SingletonEager getInstance(){
        return instance;
    }

    //SingletonMethods+Operations on SingletonData
}
