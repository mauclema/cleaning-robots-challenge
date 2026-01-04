package com.volkswagen.digital.hub;

import com.volkswagen.digital.hub.infraestructure.in.CleaingRobotCliAdpater;

public class Main {
    public static void main(String[] args) {
        CleaingRobotCliAdpater cli = new CleaingRobotCliAdpater();
        cli.listen();
    }
}