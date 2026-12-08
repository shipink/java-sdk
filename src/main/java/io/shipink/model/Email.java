package io.shipink.model;

public class Email {
    private String main;
    private String work;

    public String getMain() {
        return main;
    }

    public Email setMain(String main) {
        this.main = main;
        return this;
    }

    public String getWork() {
        return work;
    }

    public Email setWork(String work) {
        this.work = work;
        return this;
    }
}
