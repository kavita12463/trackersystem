package com.productivitytracker.tracker.util;

import com.sun.jna.Native;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.win32.StdCallLibrary;

public class WindowTracker {

    public interface User32 extends StdCallLibrary {
        User32 INSTANCE = Native.load("user32", User32.class);

        WinDef.HWND GetForegroundWindow();
        int GetWindowTextA(WinDef.HWND hWnd, byte[] lpString, int nMaxCount);
    }

    public static String getActiveWindowTitle() {
        byte[] windowText = new byte[512];

        WinDef.HWND hWnd = User32.INSTANCE.GetForegroundWindow();
        User32.INSTANCE.GetWindowTextA(hWnd, windowText, 512);

        return Native.toString(windowText);
    }
}