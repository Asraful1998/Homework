
public class Main {
    public static void main(String[] args) throws Exception {

        OMasyvas<String> masyvas = new OMasyvas<>(3);

        masyvas.set(0, "value1");
        masyvas.set(1, "value2");
        masyvas.set(2, "value3");

        System.out.println(masyvas);

        System.out.println(masyvas.get(1));
    }
}
