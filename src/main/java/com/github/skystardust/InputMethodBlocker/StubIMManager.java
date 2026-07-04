package com.github.skystardust.InputMethodBlocker;

public class StubIMManager implements IMPlatform {
    @Override
    public void activeInputMethod(String windowName) {
    }

    @Override
    public void inactiveInputMethod(String windowName) {
    }

    @Override
    public boolean isAvailable() {
        return true;
    }
}
