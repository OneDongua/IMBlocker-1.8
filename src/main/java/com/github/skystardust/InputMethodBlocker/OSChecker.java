package com.github.skystardust.InputMethodBlocker;

public class OSChecker {
    public static OSType getOsType() {
        String osName = System.getProperty("os.name").toLowerCase();
        String osArch = System.getProperty("os.arch");

        if (osName.contains("win")) {
            return osArch.contains("64") ? OSType.WIN_X64 : OSType.WIN_X32;
        } else if (osName.contains("linux") || osName.contains("nux")) {
            return OSType.LINUX;
        }
        return OSType.UNKNOWN;
    }

    public enum OSType {
        WIN_X32, WIN_X64, LINUX, UNKNOWN
    }
}
