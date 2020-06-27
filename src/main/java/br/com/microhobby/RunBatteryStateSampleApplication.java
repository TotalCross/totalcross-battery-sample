package br.com.microhobby;

import totalcross.TotalCrossApplication;

public class RunBatteryStateSampleApplication {
    public static void main(String [] args) {
        TotalCrossApplication.run(BatteryStateSample.class,
                                  "/scr", "1024x600");
        
        /*TotalCrossApplication.run(BatteryStateSample.class,
                                  "/scr", "640x480");*/
    }
}
