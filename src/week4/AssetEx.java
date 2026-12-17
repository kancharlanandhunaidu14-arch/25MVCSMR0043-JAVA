package week4;

import org.w3c.dom.ls.LSOutput;

class raju {
    int asset() {
        return 50000;

    }

}

class sai extends raju {
    int asset() {
        return 65000;
    }
}

public class AssetEx {
    public static void main(String[] args) {


        raju obj = new raju();
        System.out.println(obj.asset());
    }
}
