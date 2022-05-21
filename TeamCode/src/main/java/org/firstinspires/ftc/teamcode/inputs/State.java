package org.firstinspires.ftc.teamcode.inputs;

import java.util.HashMap;

public class State {
    String[] keys;
    double[] values;
    HashMap<String, Double> state;

    public State(){
        state = new HashMap<String, Double>();
    }

    public double getValue(String key){
        return state.get(key);
    }

    public void setValue(String key, double value){
        state.put(key, value);
    }
}
