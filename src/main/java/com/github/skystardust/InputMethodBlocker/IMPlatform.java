package com.github.skystardust.InputMethodBlocker;

public interface IMPlatform {
    void activeInputMethod(String windowName);
    void inactiveInputMethod(String windowName);
    boolean isAvailable();
}
