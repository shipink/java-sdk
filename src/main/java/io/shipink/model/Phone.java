package io.shipink.model;

public class Phone {
    private String main;
    private String work;
    private String cell;
    private String code;

    /** With country code, e.g. 905321234567. */
    public String getMain() {
        return main;
    }

    public Phone setMain(String main) {
        this.main = main;
        return this;
    }

    public String getWork() {
        return work;
    }

    public Phone setWork(String work) {
        this.work = work;
        return this;
    }

    public String getCell() {
        return cell;
    }

    public Phone setCell(String cell) {
        this.cell = cell;
        return this;
    }

    public String getCode() {
        return code;
    }

    public Phone setCode(String code) {
        this.code = code;
        return this;
    }
}
