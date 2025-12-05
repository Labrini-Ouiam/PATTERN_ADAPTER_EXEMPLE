package labrini.ouiam.Adapter;

import labrini.ouiam.Computer.TV;
import labrini.ouiam.Computer.VGA;

public class HdmiVgaAdapterH extends TV implements VGA {
    @Override
    public void print(String message) {
        System.out.println("=========== Adapter   ===============");
        byte[] data= message.getBytes();
        super.view(data);
        System.out.println("=========== Adapter  ===============");
    }
}
