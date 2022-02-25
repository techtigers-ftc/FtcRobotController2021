package org.firstinspires.ftc.teamcode.utils;

import org.firstinspires.ftc.teamcode.controllers.hops.IHop;

import java.util.ArrayList;

public class HopBuilder {
    private ArrayList hops;

    public HopBuilder(){
        this.hops = new ArrayList<IHop>();
    }

    public HopBuilder add(IHop hop){
        this.hops.add(hop);
        return this;
    }

    public HopBuilder add(IHop[] hops){
        for (IHop hop: hops){
            this.hops.add(hop);
        }
        return this;
    }

//    public IHop[] build(){
////        IHop[] newHops = new IHop[this.hops.size()];
////        IHop hop;
////        for ((IHop) hop: this.hops){
////            newHops[this.hops[hop]]
////        }
////        return (IHop[]) this.hops.toArray();
//    }
}
