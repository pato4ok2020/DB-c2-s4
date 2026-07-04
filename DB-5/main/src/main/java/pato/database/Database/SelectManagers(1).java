package pato.database.Database;

import pato.database.Selects.SelectDatabase1;
import pato.database.Selects.SelectDatabase2;
import pato.database.Selects.SelectDatabase3;

public class SelectManagers {
    private SelectDatabase1 selecDatabase1;
    private SelectDatabase2 selecDatabase2;
    private SelectDatabase3 selecDatabase3;

    public SelectManagers() {
        this.selecDatabase1 = new SelectDatabase1();
        this.selecDatabase2 = new SelectDatabase2();
        this.selecDatabase3 = new SelectDatabase3();
    }

    public SelectDatabase1 getSelectDatabase1() {
        return selecDatabase1;
    }

    public SelectDatabase2 getSelectDatabase2() {
        return selecDatabase2;
    }

    public SelectDatabase3 getSelectDatabase3() {
        return selecDatabase3;
    }
}
