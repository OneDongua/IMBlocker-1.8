package com.github.skystardust.InputMethodBlocker;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class LinuxIMManager implements IMPlatform {
    private IMFramework framework = IMFramework.IBUS;
    private boolean available = false;
    private String ibusIMEEngine = "";

    public LinuxIMManager() {
        detectFramework();
    }

    private void detectFramework() {
        String fcitx5State = execAndGetFirstLine("pgrep", "-l", "fcitx5");
        if (fcitx5State != null && !fcitx5State.isEmpty()) {
            framework = IMFramework.FCITX5;
            available = true;
        } else {
            framework = IMFramework.IBUS;
            String currentEngine = execAndGetFirstLine("ibus", "engine");
            if (currentEngine != null && !currentEngine.isEmpty()
                    && !currentEngine.startsWith("xkb:")) {
                ibusIMEEngine = currentEngine;
                available = true;
            } else {
                available = false;
            }
        }
    }

    private String execAndGetFirstLine(String... command) {
        try {
            Process process = Runtime.getRuntime().exec(command);
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line = reader.readLine();
            reader.close();
            return line;
        } catch (IOException e) {
            return null;
        }
    }

    @Override
    public void activeInputMethod(String windowName) {
        if (!available) return;
        try {
            switch (framework) {
                case FCITX5:
                    Runtime.getRuntime().exec(new String[]{"fcitx5-remote", "-o"});
                    break;
                case IBUS:
                    if (!ibusIMEEngine.isEmpty()) {
                        Runtime.getRuntime().exec(new String[]{"ibus", "engine", ibusIMEEngine});
                    }
                    break;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void inactiveInputMethod(String windowName) {
        if (!available) return;
        try {
            switch (framework) {
                case FCITX5:
                    Runtime.getRuntime().exec(new String[]{"fcitx5-remote", "-c"});
                    break;
                case IBUS:
                    Runtime.getRuntime().exec(new String[]{"ibus", "engine", "xkb:us::eng"});
                    break;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    private enum IMFramework {
        IBUS, FCITX5
    }
}
