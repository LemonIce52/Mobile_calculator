package com.example.calculator.calculateModule;

import java.util.Map;

/**
 * This class provides command execution and returns the result as a string.
 * <blockquote><pre>
 *     calculator.ApplyCommand comm = new calculator.ApplyCommand();
 *     comm.printList(); //return list variables in type String
 *     comm.clearList(); //return "Clear successes" and clear list variables
 * </blockquote></pre>
 * */
class ApplyCommand {

    private final CalcVariables comm = new CalcVariables();

    public String applyComm(String command, String name) {
        if (command.equals("print")) {
            if (name.isEmpty()) {
                return printList();
            } else {
                return printVar(name);
            }
        } else if (command.equals("clear")) {
            return clearList();
        }

        return "Command is incorrect!";
    }

    private String printVar(String name) {
        double var = comm.getVariables(name);
        if (Double.isNaN(var)) {
            return "Variable is not find!";
        } else {
            return name + " = " + var;
        }
    }

    private String printList() {
        Map<String, Double> listVariables = comm.getListVariables();
        StringBuilder stringBuild = new StringBuilder();
        for (String key : listVariables.keySet())
            stringBuild.append(key).append(" = ").append(listVariables.get(key)).append("\n");

        return stringBuild.toString();
    }

    private String clearList() {
        comm.clearList();
        return "Clear successes";
    }
}