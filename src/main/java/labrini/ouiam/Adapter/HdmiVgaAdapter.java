package labrini.ouiam.Adapter;

import labrini.ouiam.Computer.HDMI;
import labrini.ouiam.Computer.VGA;

public class HdmiVgaAdapter implements VGA {
    //pattern adapter
    private HDMI hdmiDevice;
    @Override
    public void print(String message) {
        System.out.println("=========== Adapter converts VGA to HDMI ===============");
        byte[] data= message.getBytes();
        hdmiDevice.view(data);
        System.out.println("=========== Adapter converts VGA to HDMI ===============");
    }

    public void setHdmiDevice(HDMI hdmiDevice) {
        this.hdmiDevice = hdmiDevice;
    }
}
