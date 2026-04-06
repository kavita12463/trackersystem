package com.productivitytracker.tracker.util;



import com.sun.jna.Structure;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.win32.StdCallLibrary;

import java.util.Arrays;
import java.util.List;

public class IdleDetector {

    public interface User32 extends StdCallLibrary {
        User32 INSTANCE = com.sun.jna.Native.load("user32", User32.class);

        boolean GetLastInputInfo(LASTINPUTINFO result);
    }

    public static class LASTINPUTINFO extends Structure {
        public int cbSize = 8;
        public int dwTime;

        @Override
        protected List<String> getFieldOrder() {
            return Arrays.asList("cbSize", "dwTime");
        }
    }

    public static long getIdleTime() {
        LASTINPUTINFO info = new LASTINPUTINFO();
        User32.INSTANCE.GetLastInputInfo(info);

        return Kernel32.INSTANCE.GetTickCount() - info.dwTime;
    }

    public static boolean isIdle(long thresholdMillis) {
        return getIdleTime() > thresholdMillis;
    }
}