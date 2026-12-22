package com.tirlauncher.mojo;

import java.util.ArrayList;
import java.util.List;

public class GameArguments {

    private final List<String> arguments = new ArrayList<>();

    public void addArgument(String argument) {
        if (argument != null && !argument.isEmpty()) {
            arguments.add(argument);
        }
    }

    public List<String> getArguments() {
        return new ArrayList<>(arguments);
    }

    public void clear() {
        arguments.clear();
    }
}
