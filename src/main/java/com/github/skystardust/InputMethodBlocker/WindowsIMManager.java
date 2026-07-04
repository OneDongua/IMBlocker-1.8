package com.github.skystardust.InputMethodBlocker;

public class WindowsIMManager implements IMPlatform {
    private final boolean nativeLoaded;

    public WindowsIMManager(boolean nativeLoaded) {
        this.nativeLoaded = nativeLoaded;
    }

    @Override
    public void activeInputMethod(String windowName) {
        if (nativeLoaded) {
            NativeUtils.activeInputMethod(windowName);
        }
    }

    @Override
    public void inactiveInputMethod(String windowName) {
        if (nativeLoaded) {
            NativeUtils.inactiveInputMethod(windowName);
        }
    }

    @Override
    public boolean isAvailable() {
        return nativeLoaded;
    }
}
